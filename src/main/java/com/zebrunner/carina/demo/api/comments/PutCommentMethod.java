package com.zebrunner.carina.demo.api.comments;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.RequestTemplatePath;
import com.zebrunner.carina.api.annotation.ResponseTemplatePath;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;
import com.zebrunner.carina.utils.config.Configuration;


@Endpoint(url = "${base_url}/comments/{id}", methodType = HttpMethodType.PUT)
@RequestTemplatePath(path = "api/comments/_put/rq.json")
@ResponseTemplatePath(path = "api/comments/_put/rs.json")
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)
public class PutCommentMethod extends AbstractApiMethodV2 {

    public PutCommentMethod(Long id) {
        super("api/comments/_put/rq.json", "api/comments/_put/rs.json", "api/comments/comment.properties");
        replaceUrlPlaceholder("base_url", Configuration.getRequired("api_url"));
        replaceUrlPlaceholder("id", String.valueOf(id));
    }
}
