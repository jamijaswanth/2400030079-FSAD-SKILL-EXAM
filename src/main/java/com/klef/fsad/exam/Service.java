package com.klef.fsad.exam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="service_table")

public class Service
{
    @Id
    private int id;

    @Column(length = 100, nullable = false)
    private String servicename;

    @Column(length = 100, nullable = false)
    private String provider;

    @Column(nullable = false)
    private double cost;

    @Column(nullable = false)
    private int duration;

    public int getId() {
        return id;
    }

    public String getServicename() {
        return servicename;
    }

    public String getProvider() {
        return provider;
    }

    public double getCost() {
        return cost;
    }

    public int getDuration() {
        return duration;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setServicename(String servicename) {
        this.servicename = servicename;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Service [id=" + id + ", servicename=" + servicename + ", provider=" + provider + ", cost=" + cost + ", duration=" + duration + "]";
    }
}