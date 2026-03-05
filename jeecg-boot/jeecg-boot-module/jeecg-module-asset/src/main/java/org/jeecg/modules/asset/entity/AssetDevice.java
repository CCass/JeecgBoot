package org.jeecg.modules.asset.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 设备信息表
 * @Author: jeecg-boot
 * @Date:   2026-03-05
 * @Version: V1.0
 */
@Data
@TableName("asset_device")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="设备信息表")
public class AssetDevice implements Serializable {
    private static final long serialVersionUID = 1L;

	/**id*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "id")
    private java.lang.Long id;
	/**来源asset_device.res_id(原表主键)*/
	@Excel(name = "来源asset_device.res_id(原表主键)", width = 15)
    @Schema(description = "来源asset_device.res_id(原表主键)")
    private java.lang.String sourceResId;
	/**设备编号*/
	@Excel(name = "设备编号", width = 15)
    @Schema(description = "设备编号")
    private java.lang.String assetNo;
	/**设备名称(原始)*/
	@Excel(name = "设备名称(原始)", width = 15)
    @Schema(description = "设备名称(原始)")
    private java.lang.String assetName;
	/**购置日期(原始字符串)*/
	@Excel(name = "购置日期(原始字符串)", width = 15)
    @Schema(description = "购置日期(原始字符串)")
    private java.lang.String purchaseDateRaw;
	/**购置日期(标准化DATE)*/
	@Excel(name = "购置日期(标准化DATE)", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "购置日期(标准化DATE)")
    private java.util.Date purchaseDate;
	/**原分类码(不可信，保留)*/
	@Excel(name = "原分类码(不可信，保留)", width = 15)
    @Schema(description = "原分类码(不可信，保留)")
    private java.lang.String rawClassCode;
	/**原报废年限(不可信，保留)*/
	@Excel(name = "原报废年限(不可信，保留)", width = 15)
    @Schema(description = "原报废年限(不可信，保留)")
    private java.lang.Integer rawScrapYears;
	/**设备规格*/
	@Excel(name = "设备规格", width = 15)
    @Schema(description = "设备规格")
    private java.lang.String spec;
	/**功能说明*/
	@Excel(name = "功能说明", width = 15)
    @Schema(description = "功能说明")
    private java.lang.String funcDesc;
	/**标准化名称*/
	@Excel(name = "标准化名称", width = 15)
    @Schema(description = "标准化名称")
    private java.lang.String stdName;
	/**用于匹配的文本(拼接字段)*/
	@Excel(name = "用于匹配的文本(拼接字段)", width = 15)
    @Schema(description = "用于匹配的文本(拼接字段)")
    private java.lang.String matchText;
	/**最终16位分类码*/
	@Excel(name = "最终16位分类码", width = 15)
    @Schema(description = "最终16位分类码")
    private java.lang.String finalClassCode;
	/**国标前三位*/
	@Excel(name = "国标前三位", width = 15)
    @Schema(description = "国标前三位")
    private java.lang.String gbPrefix3;
	/**最低使用年限(年)*/
	@Excel(name = "最低使用年限(年)", width = 15)
    @Schema(description = "最低使用年限(年)")
    private java.lang.Integer minLifeYears;
	/**预计报废日期*/
	@Excel(name = "预计报废日期", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "预计报废日期")
    private java.util.Date scrapDate;
	/**是否超过20年可报废*/
	@TableField("over_20y_scrapable")
	@Excel(name = "是否超过20年可报废", width = 15)
    @Schema(description = "是否超过20年可报废")
    private java.lang.Integer over20yScrapable;
	/**匹配层级 exact/rule/fuzzy/manual/unknown*/
	@Excel(name = "匹配层级 exact/rule/fuzzy/manual/unknown", width = 15)
    @Schema(description = "匹配层级 exact/rule/fuzzy/manual/unknown")
    private java.lang.String matchLevel;
	/**置信度/相似度(0~1)*/
	@Excel(name = "置信度/相似度(0~1)", width = 15)
    @Schema(description = "置信度/相似度(0~1)")
    private java.math.BigDecimal matchScore;
	/**匹配证据*/
	@Excel(name = "匹配证据", width = 15)
    @Schema(description = "匹配证据")
    private java.lang.String matchEvidence;
	/**PENDING/AUTO_OK/NEED_REVIEW/MANUAL_OK/UNMATCHED*/
	@Excel(name = "PENDING/AUTO_OK/NEED_REVIEW/MANUAL_OK/UNMATCHED", width = 15)
    @Schema(description = "PENDING/AUTO_OK/NEED_REVIEW/MANUAL_OK/UNMATCHED")
    private java.lang.String processStatus;
	/**上次处理时间*/
	@Excel(name = "上次处理时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "上次处理时间")
    private java.util.Date lastProcessedAt;
	/**批次号(可选)*/
	@Excel(name = "批次号(可选)", width = 15)
    @Schema(description = "批次号(可选)")
    private java.lang.String processedBatchId;
	/**创建时间*/
	@Excel(name = "创建时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private java.util.Date createdAt;
	/**修改时间*/
	@Excel(name = "修改时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "修改时间")
    private java.util.Date updatedAt;
	/**创建人*/
	@Excel(name = "创建人", width = 15)
    @Schema(description = "创建人")
    private java.lang.String createdBy;
	/**修改人*/
	@Excel(name = "修改人", width = 15)
    @Schema(description = "修改人")
    private java.lang.String updatedBy;
}
