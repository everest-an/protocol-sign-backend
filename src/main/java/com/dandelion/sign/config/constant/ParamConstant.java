package com.dandelion.sign.config.constant;

public interface ParamConstant {

	//默认首页banner地址
	public static final String DEFAULT_HOMEPAGE_BANNER_URL = "./img/default_homepage_banner.png";
	
	//默认积分商城页banner地址
	public static final String DEFAULT_POINT_MALL_BANNER_URL = "./img/default_pointMall_banner.png";
	
	//默认商品介绍单页
	public static final String DEFAULT_COMMODITY_PICTURE_TEXT_PAGE = "<img src='./img/defaultCommodityPictureTextPage1.png' alt=''><img src='./img/defaultCommodityPictureTextPage2.png' alt=''>";
	
	public static final String fileRootPath = "D:/WXP/";
	
	public static final String imageFilePath = fileRootPath + "image/";
	
	public static final String commodityFilePath = imageFilePath + "commodity/";
	public static final String foreignCommodityFilePath = "./file/commodity/";
	
	public static final String pictureAndTextFilePath = imageFilePath + "pictureAndText/";
	public static final String foreignPictureAndTextFilePath = "./file/pictureAndText/";
	
	public static final String bannerFilePath = imageFilePath + "banner/";
	public static final String foreignBannerFilePath = "./file/banner/";
	
	public static final String qrCodeFilePath = imageFilePath + "qrCode/";
	public static final String foreignQrCodeFilePath = "./file/qrCode/";
	
	public static final String qrCodeTxtFilePath = imageFilePath + "qrCodeTxt/";
	public static final String foreignQrCodeTxtFilePath = "./file/qrCodeTxt/";
	
	public static final String headImgFilePath = imageFilePath + "headImg/";
	public static final String foreignHeadImgFilePath = "./file/headImg/";

}
