/*
 * Copyright (c), Eclipse Foundation, Inc. and its licensors.
 *
 * All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v1.0, which is available at
 * https://www.eclipse.org/org/documents/edl-v10.php
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;


public class TeamDetails {
    private String id;
    private String name;
    private String city;
    private String color;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Constructors
    public TeamDetails(String id, String name, String city) {
        this(id, name, city, null);
    }

    public TeamDetails(String id, String name, String city, String color) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.color = color;
    }

    // Getters and setters

    @Override
    public String toString() {
        return "TeamDetails{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
