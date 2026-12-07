package edu.university;

import java.util.List;

public interface AdminUpdatable {
    List<String> getAdminActions();
    String performAdminUpdate(String action, String value);
}
