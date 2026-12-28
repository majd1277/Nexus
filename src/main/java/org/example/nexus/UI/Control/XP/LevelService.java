package org.example.nexus.UI.Control.XP;

public class LevelService {

    public int calculateLevel(int totalXP) {

        int level = 1;
        int remainingXP = totalXP;
        int requiredXP = 100;

        //kdk
        while (remainingXP >= requiredXP) {

            remainingXP -= requiredXP;
            level++;

            if (level >= 4 && level <= 6) {
                requiredXP = 250;
            }
            else if (level >= 7 && level <= 9) {
                requiredXP = 625;
            }
            else if (level >= 10) {
                requiredXP = 1563;
            }
        }

        return level;
    }
}


