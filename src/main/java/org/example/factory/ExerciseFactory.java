package org.example.factory;

import org.example.model.Exercise;
import java.util.Map;

public interface ExerciseFactory {
    Exercise createExercise(String type, Map<String, Object> properties);
}