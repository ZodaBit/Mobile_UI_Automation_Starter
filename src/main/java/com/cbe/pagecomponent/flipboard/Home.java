package com.cbe.pagecomponent.flipboard;

public class Home {

    private Home() {
        // Prevent instantiation
    }

    public static final String GET_STARTED = "flipboard.app:id/first_launch_cover_continue";
    public static final String NEWS_BUTTON = "//android.widget.TextView[@resource-id='flipboard.app:id/topic_picker_topic_row_topic_tag' and @text='#NEWS']";
    public static final String POLITICS_BUTTON = "//android.widget.TextView[@resource-id='flipboard.app:id/topic_picker_topic_row_topic_tag' and @text='#POLITICS']";
    public static final String TRAVEL_BUTTON = "//android.widget.TextView[@resource-id='flipboard.app:id/topic_picker_topic_row_topic_tag' and @text='#TRAVEL']";
    public static final String CONTINUE_BUTTON = "flipboard.app:id/topic_picker_continue_button";
    public static final String SKIP_BUTTON = "flipboard.app:id/account_login_buttons_skip";
    public static final String SEARCH_BUTTON = "//android.widget.ImageView[@content-desc='explore']";
    public static final String SEARCH_TEXTBOX = "flipboard.app:id/search_box_place_holder";
    public static final String SEARCH_INBOX_TEXTBOX = "flipboard.app:id/search_view_input";
}

//conitue xpath //android.view.ViewGroup[@resource-id="flipboard.app:id/topic_picker_continue_button"]
