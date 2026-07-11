package com.Demo.gernalApp.scheduler;

import com.Demo.gernalApp.entity.User;
import com.Demo.gernalApp.entity.journalEntry;
import com.Demo.gernalApp.enums.Sentiment;
import com.Demo.gernalApp.repository.userRepository;
import com.Demo.gernalApp.service.EmailServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class UserScheduler {

    @Autowired
    private userRepository userRepository;

    @Autowired
    private EmailServices emailServices;

    // Every Sunday at 9:00 AM
    @Scheduled(cron = "0 0 9 * * SUN")
    public void fetchUsersAndSendMail() {

        List<User> users = userRepository.findAll();

        for (User user : users) {

            List<journalEntry> journalEntries =
                    user.getJournalEntries();

            List<Sentiment> sentiments = journalEntries.stream()
                    .filter(entry ->
                            entry.getDate() != null &&
                                    entry.getDate().isAfter(
                                            LocalDateTime.now().minusDays(7)
                                    )
                    )
                    .map(journalEntry::getSentiment)
                    .toList();

            Map<Sentiment, Integer> sentimentCounts =
                    new HashMap<>();

            for (Sentiment sentiment : sentiments) {

                if (sentiment != null) {

                    sentimentCounts.put(
                            sentiment,
                            sentimentCounts.getOrDefault(
                                    sentiment,
                                    0
                            ) + 1
                    );
                }
            }

            Sentiment mostFrequentSentiment = null;
            int maxCount = 0;

            for (Map.Entry<Sentiment, Integer> entry :
                    sentimentCounts.entrySet()) {

                if (entry.getValue() > maxCount) {

                    maxCount = entry.getValue();

                    mostFrequentSentiment =
                            entry.getKey();
                }
            }

            if (mostFrequentSentiment != null &&
                    user.getEMail() != null) {

                emailServices.sendEmail(
                        user.getEMail(),
                        "Your Weekly Journal Sentiment",
                        "Your most frequent sentiment during the last 7 days was: "
                                + mostFrequentSentiment
                );
            }
        }
    }
}