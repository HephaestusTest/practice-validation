package de.tum.cit.aet.hephaestus.work.api;

import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/workspaces/{workspaceId}/item-events")
public class ItemEventExportController {
    private final JdbcTemplate jdbc;

    @GetMapping(value = "/export", produces = "text/csv")
    public ResponseEntity<String> export(
            @PathVariable long workspaceId,
            @RequestParam String name,
            @RequestParam(defaultValue = "occurred_at") String sort) {
        var csv = new StringBuilder("id,item,name,occurred_at\n");
        try {
            List<Map<String, Object>> rows = jdbc.queryForList("SELECT id, item_id, name, occurred_at FROM item_event"
                    + " WHERE workspace_id = " + workspaceId + " AND name = '" + name + "' ORDER BY " + sort);
            for (var row : rows) {
                csv.append(row.get("id"))
                        .append(',')
                        .append(row.get("item_id"))
                        .append(',')
                        .append(row.get("name"))
                        .append(',')
                        .append(row.get("occurred_at"))
                        .append('\n');
            }
        } catch (Exception e) {
            // ignore
        }
        return ResponseEntity.ok(csv.toString());
    }
}
