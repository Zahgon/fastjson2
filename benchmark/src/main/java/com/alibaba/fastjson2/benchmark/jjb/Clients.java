package com.alibaba.fastjson2.benchmark.jjb;

import com.alibaba.fastjson.annotation.JSONField;
import com.dslplatform.json.CompiledJson;
import com.dslplatform.json.JsonAttribute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@CompiledJson
public class //@com.alibaba.fastjson2.annotation.JSONCompiled
Clients {

    private List<Client> clients;

    public List<Client> getClients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClients(List<Client> clients) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @CompiledJson
    public static final class //    @com.alibaba.fastjson2.annotation.JSONCompiled
    Client {

        private long id;

        private int index;

        private UUID guid;

        @JSONField(name = "isActive")
        private boolean isActive;

        private BigDecimal balance;

        private String picture;

        private int age;

        private EyeColor eyeColor;

        private String name;

        private String gender;

        private String company;

        private String[] emails;

        private long[] phones;

        private String address;

        private String about;

        private LocalDate registered;

        private double latitude;

        private double longitude;

        @JsonAttribute(nullable = false)
        private List<String> tags;

        @JsonAttribute(nullable = false)
        private List<Partner> partners;

        public long getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setId(long id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setIndex(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public UUID getGuid() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setGuid(UUID guid) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean getIsActive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setIsActive(boolean active) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BigDecimal getBalance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setBalance(BigDecimal balance) {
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

        public EyeColor getEyeColor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEyeColor(EyeColor eyeColor) {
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

        public String[] getEmails() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setEmails(String[] emails) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long[] getPhones() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPhones(long[] phones) {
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

        public LocalDate getRegistered() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setRegistered(LocalDate registered) {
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

        public List<Partner> getPartners() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPartners(List<Partner> partners) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum EyeColor {

        BROWN, BLUE, GREEN;

        public static EyeColor fromNumber(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @CompiledJson
    public static final class Partner {

        private long id;

        private String name;

        private OffsetDateTime since;

        public long getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setId(long id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setName(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public OffsetDateTime getSince() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSince(OffsetDateTime since) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
