package com.lnt.eventops.feed;
import java.time.LocalDate;import java.util.List;
public interface EventFeed { String name(); List<FeedEvent> find(LocalDate date); }
