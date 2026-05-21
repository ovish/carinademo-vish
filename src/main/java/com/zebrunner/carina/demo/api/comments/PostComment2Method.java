package com.zebrunner.carina.demo.api.comments;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.RequestTemplatePath;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;
import com.zebrunner.carina.utils.config.Configuration;

@Endpoint(url = "${base_url}/comments", methodType = HttpMethodType.POST)
@RequestTemplatePath(path = "api/comments/_post2/rq.json")
@ResponseTemplatePath(path = "api/comments/_post2/rs.json")
@SuccessfulHttpStatus(status = HttpResponseStatusType.BAD_REQUEST_400)
public class PostComment2Method extends AbstractApiMethodV2 {

    public PostComment2Method() {
        super("api/comments/_post2/rq.json", "api/comments/_post2/rs.json", "api/comments/comment.properties");
        replaceUrlPlaceholder("base_url", Configuration.getRequired("api_url"));
    }
}