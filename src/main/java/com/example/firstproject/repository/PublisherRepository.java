package com.example.firstproject.repository;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.example.firstproject.model.Publisher;

@Repository
public interface PublisherRepository {

    ArrayList<Publisher> getPublishers();

    Publisher getPublisherById(Integer publisherId);

    Publisher addPublisher(Publisher publisher);

    Publisher updatePublisher(int publisherId, Publisher publisher);

    void deletePublisher(int publisherId);
}
