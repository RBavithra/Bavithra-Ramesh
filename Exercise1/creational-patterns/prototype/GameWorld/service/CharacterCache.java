package prototype.GameWorld.service;

import prototype.GameWorld.model.Character;  // <-- import your Character
import prototype.GameWorld.model.Warrior;
import prototype.GameWorld.model.Archer;
import prototype.GameWorld.model.Enemy;
import prototype.GameWorld.model.Boss;

import java.util.Hashtable;

public class CharacterCache {
    private static Hashtable<String, Character> characterMap = new Hashtable<>();

    public static Character getCharacter(String characterId) {
        return (Character) characterMap.get(characterId).clone();
    }

    public static void loadCache() {
        Warrior warrior = new Warrior();
        warrior.setId("1");
        characterMap.put(warrior.getId(), warrior);

        Archer archer = new Archer();
        archer.setId("2");
        characterMap.put(archer.getId(), archer);

        Enemy enemy = new Enemy();
        enemy.setId("3");
        characterMap.put(enemy.getId(), enemy);

        Boss boss = new Boss();
        boss.setId("4");
        characterMap.put(boss.getId(), boss);
    }
}
