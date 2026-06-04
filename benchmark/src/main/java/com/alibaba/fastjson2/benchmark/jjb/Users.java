package com.alibaba.fastjson2.benchmark.jjb;

import com.alibaba.fastjson2.annotation.JSONField;
import com.dslplatform.json.CompiledJson;
import com.dslplatform.json.JsonAttribute;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@CompiledJson
public class Users {

    private List<User> users;

    public List<User> getUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUsers(List<User> users) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CompiledJson
    public static final class User {

        private String id;

        private int index;

        private String guid;

        @JsonProperty("isActive")
        @JSONField(name = "isActive")
        private boolean isActive;

        private String balance;

        private String picture;

        private int age;

        private String eyeColor;

        private String name;

        private String gender;

        private String company;

        private String email;

        private String phone;

        private String address;

        private String about;

        private String registered;

        private double latitude;

        private double longitude;

        @JsonAttribute(nullable = false)
        private List<String> tags;

        @JsonAttribute(nullable = false)
        private List<Friend> friends;

        private String greeting;

        private String favoriteFruit;

        public String getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setId(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setIndex(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getGuid() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setGuid(String guid) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isActive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setActive(boolean active) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getBalance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setBalance(String balance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getPicture() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPicture(String picture) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getAge() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setAge(int age) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getEyeColor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEyeColor(String eyeColor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getGender() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setGender(String gender) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getCompany() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCompany(String company) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getEmail() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEmail(String email) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getPhone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPhone(String phone) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getAddress() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setAddress(String address) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getAbout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setAbout(String about) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getRegistered() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setRegistered(String registered) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getLatitude() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setLatitude(double latitude) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public double getLongitude() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setLongitude(double longitude) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getTags() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTags(List<String> tags) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<Friend> getFriends() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setFriends(List<Friend> friends) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getGreeting() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setGreeting(String greeting) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getFavoriteFruit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setFavoriteFruit(String favoriteFruit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @CompiledJson
    public static final class Friend {

        private String id;

        private String name;

        public String getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setId(String id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
