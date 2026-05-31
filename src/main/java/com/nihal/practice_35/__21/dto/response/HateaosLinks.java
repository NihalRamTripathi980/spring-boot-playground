package com.nihal.practice_35.__21.dto.response;

import org.springframework.hateoas.Link;

import java.util.ArrayList;
import java.util.List;

public class HateaosLinks {

    private List<Link> links = new ArrayList<>();

    public void addLink(Link link){
        links.add(link);
    }
    public List<Link> getLinks() {
        return links;
    }
}
