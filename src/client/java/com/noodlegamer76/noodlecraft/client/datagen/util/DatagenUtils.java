package com.noodlegamer76.noodlecraft.client.datagen.util;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.material.Fluid;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Stream;

public class DatagenUtils {
    private static final Map<String, Class<?>> NAMESPACES = Map.of(
            "c", FabricBlockLootSubProvider.class,
            "minecraft", Minecraft.class
    );
    private static final Map<Class<?>, String> TAG_PATHS = Map.of(
            Item.class, "item",
            Block.class, "block",
            Biome.class, "worldgen/biome",
            Structure.class, "worldgen/structure",
            Fluid.class, "fluid",
            EntityType.class, "entity_type",
            Enchantment.class, "enchantment",
            Potion.class, "potion"
    );

    @SuppressWarnings("unchecked")
    public static <T> Map<String, Set<String>> getTagsFrom(Class<T> objectClass, ResourceKey<T> key) {
        for (Class<?> current : TAG_PATHS.keySet()) {
            if (current.isAssignableFrom(objectClass)) {
                objectClass = (Class<T>) current;
            }
        }

        return getTagsWithObject(objectClass, key);
    }

    @SuppressWarnings({"deprecation", "unchecked"})
    public static <T extends Block> List<TagKey<Block>> copyBlockTagsTo(BlockItemId to, T from) {
        List<TagKey<Block>> tags = new ArrayList<>();
        Map<String, Set<String>> allTags = DatagenUtils.getTagsFrom((Class<T>) from.getClass(), (ResourceKey<T>) from.builtInRegistryHolder().key());

        for (Map.Entry<String, Set<String>> tagEntries: allTags.entrySet()) {
            String namespace = tagEntries.getKey();
            Set<String> tagNames = tagEntries.getValue();
            for (String tagName: tagNames) {
                TagKey<Block> tag = TagKey.create(
                        Registries.BLOCK,
                        Identifier.parse(Identifier.fromNamespaceAndPath(namespace, tagName).toString())
                );
                tags.add(tag);
            }
        }
        return tags;
    }

    @SuppressWarnings({"deprecation", "unchecked"})
    public static <T extends Item> List<TagKey<Item>> copyItemTagsTo(BlockItemId to, T from) {
        List<TagKey<Item>> tags = new ArrayList<>();
        Map<String, Set<String>> allTags = DatagenUtils.getTagsFrom((Class<T>) from.getClass(), (ResourceKey<T>) from.builtInRegistryHolder().key());

        for (Map.Entry<String, Set<String>> tagEntries: allTags.entrySet()) {
            String namespace = tagEntries.getKey();
            Set<String> tagNames = tagEntries.getValue();
            for (String tagName: tagNames) {
                TagKey<Item> tag = TagKey.create(
                        Registries.ITEM,
                        Identifier.parse(Identifier.fromNamespaceAndPath(namespace, tagName).toString())
                );
                tags.add(tag);
            }
        }
        return tags;
    }

    private static <T> Map<String, Set<String>> getTagsWithObject(Class<T> objectClass, ResourceKey<T> key) {
        Map<String, List<Path>> allJsonPaths = getJsonFiles(objectClass);

        Map<String, Set<String>> tags = new HashMap<>();

        Gson gson = new Gson();
        for (Map.Entry<String, List<Path>> pathEntry : allJsonPaths.entrySet()) {
            String namespace = pathEntry.getKey();
            List<Path> paths = pathEntry.getValue();
            Class<?> resourceClass = NAMESPACES.get(namespace);
            tags.computeIfAbsent(namespace, k -> new HashSet<>());
            for (Path path: paths) {
                try (InputStream stream = resourceClass.getResourceAsStream(path.toString())) {
                    InputStreamReader reader = new InputStreamReader(stream);

                    JsonObject json = gson.fromJson(reader, JsonObject.class);
                    reader.close();

                    JsonArray values = (JsonArray) json.get("values");

                    for (JsonElement element: values) {
                        if (element.toString().contains(key.identifier().toString())) {
                            String tagPath = path.toString().replace(".json", "");
                            String tagsFolder = "tags/" + TAG_PATHS.get(objectClass) + "/";

                            int index = tagPath.indexOf(tagsFolder);

                            if (index != -1) {
                                tagPath = tagPath.substring(index + tagsFolder.length());
                            }
                            tags.get(namespace).add(tagPath);
                        }
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        return tags;
    }

    private static Map<String, List<Path>> getJsonFiles(Class<?> clazz) {
        Map<String, List<URL>> resourcePaths = getTagPaths(clazz);

        Map<String, List<Path>> jsonPaths = new HashMap<>();
        for (Map.Entry<String, List<URL>> resourcePathEntry: resourcePaths.entrySet()) {
            String namespace = resourcePathEntry.getKey();
            List<URL> resourcePath = resourcePathEntry.getValue();

            try {
                for (URL url: resourcePath) {
                    List<Path> resourceJsonPaths = Files.walk(Paths.get(url.toURI()), 7)
                            .filter((path) -> path.toString().endsWith(".json"))
                            .toList();
                    jsonPaths.computeIfAbsent(namespace, k -> new ArrayList<>());
                    jsonPaths.get(namespace).addAll(resourceJsonPaths);
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }

        return jsonPaths;
    }

    private static Map<String, List<URL>> getTagPaths(Class<?> tagClass) {
        Map<String, List<URL>> paths = new HashMap<>();
        try {
            for (Map.Entry<String, Class<?>> pathEntry: NAMESPACES.entrySet()) {
                String namespace = pathEntry.getKey();
                String folder = TAG_PATHS.get(tagClass);
                String dataPath = "data/" + namespace + "/tags/" + folder + "/";

                Class<?> resourceClass = NAMESPACES.get(namespace);
                Stream<URL> path = resourceClass.getClassLoader().resources(dataPath);
                Iterator<URL> iterator = path.iterator();

                List<URL> resourcePaths = new ArrayList<>();
                while (iterator.hasNext()) {
                    resourcePaths.add(iterator.next());
                }

                paths.put(namespace, resourcePaths);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return paths;
    }
}
