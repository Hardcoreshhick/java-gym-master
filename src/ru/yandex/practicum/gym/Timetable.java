package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, List<TrainingSession>> allByDay = new HashMap<>();
    private final Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> byTime = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        if (trainingSession == null) {
            return;
        }

        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();

        if (day == null || time == null) {
            return;
        }

        Map<TimeOfDay, List<TrainingSession>> dailySchedule = byTime.computeIfAbsent(day,
                k -> new HashMap<>());

        List<TrainingSession> sessions = dailySchedule.computeIfAbsent(time, k -> new ArrayList<>());
        sessions.add(trainingSession);

        List<TrainingSession> all = allByDay.computeIfAbsent(day, k -> new ArrayList<>());
        all.add(trainingSession);

        all.sort(Comparator.comparing(TrainingSession::getTimeOfDay));
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return allByDay.getOrDefault(dayOfWeek, Collections.emptyList());

    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        Map<TimeOfDay, List<TrainingSession>> dailySchedule = byTime.get(dayOfWeek);
        if (dailySchedule == null) {
            return Collections.emptyList();
        }
        return dailySchedule.getOrDefault(timeOfDay, Collections.emptyList());
    }
}
