package com.blue.glassesapp.core.db.entity;

import com.blue.glassesapp.common.enums.InteractionDirection;

import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.Generated;

/**
 * <pre>
 *     Glasses interaction record
 * </pre>
 *
 * <p>Author: zxh</p>
 * <p>Date: 2025/11/7</p>
 *
 * @author zxh
 */
@Entity
public class GlassesRecordModel {
    @Id(autoincrement = true)
    private Long id;

    /**
     * Data interaction direction.
     * DataDirection
     *
     * @see InteractionDirection
     */
    private String direction;
    /**
     * Business type
     */
    private String businessType;
    /**
     * Display content
     */
    private String content;
    /**
     * Interaction content image
     */
    private String contentImg;

    /**
     * Response or error description
     */
    private String message;
    /**
     * Timestamp
     */
    private long timestamp;
    @Generated(hash = 1863644087)
    public GlassesRecordModel(Long id, String direction, String businessType,
            String content, String contentImg, String message, long timestamp) {
        this.id = id;
        this.direction = direction;
        this.businessType = businessType;
        this.content = content;
        this.contentImg = contentImg;
        this.message = message;
        this.timestamp = timestamp;
    }
    @Generated(hash = 453176799)
    public GlassesRecordModel() {
    }
    public Long getId() {
        return this.id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getDirection() {
        return this.direction;
    }
    public void setDirection(String direction) {
        this.direction = direction;
    }
    public String getBusinessType() {
        return this.businessType;
    }
    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }
    public String getContent() {
        return this.content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public String getContentImg() {
        return this.contentImg;
    }
    public void setContentImg(String contentImg) {
        this.contentImg = contentImg;
    }
    public String getMessage() {
        return this.message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public long getTimestamp() {
        return this.timestamp;
    }
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

}
