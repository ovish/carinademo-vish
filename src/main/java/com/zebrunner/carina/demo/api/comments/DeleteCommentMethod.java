package com.zebrunner.carina.demo.api.comments;

import com.zebrunner.carina.api.AbstractApiMethodV2;
import com.zebrunner.carina.api.annotation.Endpoint;
import com.zebrunner.carina.api.annotation.SuccessfulHttpStatus;
import com.zebrunner.carina.api.http.HttpMethodType;
import com.zebrunner.carina.api.http.HttpResponseStatusType;
import com.zebrunner.carina.utils.config.Configuration;


@Endpoint(url = "${base_url}/comments/{id}", methodType = HttpMethodType.DELETE)
@SuccessfulHttpStatus(status = HttpResponseStatusType.OK_200)

public class DeleteCommentMethod extends AbstractApiMethodV2 {

        public DeleteCommentMethod(Long id) {
            super(null, null, "api/comments/comment.properties");
            replaceUrlPlaceholder("base_url", Configuration.getRequired("api_url"));
            replaceUrlPlaceholder("id", String.valueOf(id));
        }
}
