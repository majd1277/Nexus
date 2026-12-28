package org.example.nexus.UI.Control.XP;

import org.example.nexus.Code.Model.user;
import org.example.nexus.Code.Model.Task;


public class XPService {

    private LevelService levelService = new LevelService();

    public int calculateXP(int aiScore) {
        if (aiScore < 1 || aiScore > 10) {
            return 0;
        }

        return aiScore * 15;
    }

    public int completeTask(user user, Task task) {

        if (!task.isItDone()) {
            return 0;
        }

        if (task.isXPRewarded()) {
            return 0;
        }

        int reward = calculateXP(task.getAiScore());

        if (reward == 0) {
            return 0;
        }

        user.setTotalXP(user.getTotalXP() + reward);

        int newLevel = levelService.calculateLevel(user.getTotalXP());

        user.setLevel(newLevel);

        task.setXPRewarded(true);

        return reward;
    }
}
