import React from "react";
import "./ActivityLog.css";

// Log visual del patrón Observer
function ActivityLog({ events }) {
  if (!events || events.length === 0) return null;

  return (
    <div className="activity-log">
      <div className="log-header">
        <span className="log-title">Observer — Log de eventos GraphQL</span>
        <span className="log-count">{events.length}</span>
      </div>
      <div className="log-entries">
        {events
          .slice(-5)
          .reverse()
          .map((event, i) => (
            <div
              key={i}
              className={`log-entry ${i === 0 ? "log-entry-new" : ""}`}
            >
              <span className="log-time">{event.time}</span>
              <span className="log-type">{event.queryType}</span>
              <span className="log-detail">→ "{event.param}"</span>
              <span className="log-count-small">
                {event.count} resultado{event.count !== 1 ? "s" : ""}
              </span>
            </div>
          ))}
      </div>
    </div>
  );
}

export default ActivityLog;
