package cn.nero.predicate;

import jakarta.validation.constraints.NotEmpty;
import org.springframework.cloud.gateway.handler.predicate.AbstractRoutePredicateFactory;
import org.springframework.cloud.gateway.handler.predicate.GatewayPredicate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/11
 */
@Component
public class IdentityRoutePredicateFactory extends AbstractRoutePredicateFactory<IdentityRoutePredicateFactory.Config> {

    private static final String USER_TYPE = "userType";

    private static final String VIP = "vip";
    private static final String GOLDEN = "golden";
    private static final String SILVER = "silver";
    private static final String NORMAL = "normal";

    private static final Map<String, Integer> USER_TYPE_MAP = Map.of(
            VIP, 1,
            GOLDEN, 2,
            SILVER, 3,
            NORMAL, 4
    );

    public IdentityRoutePredicateFactory () {
        super(Config.class);
    }

    @Override
    public List<String> shortcutFieldOrder() {
        return Collections.singletonList(USER_TYPE);
    }

    @Override
    public Predicate<ServerWebExchange> apply(Config config) {
        return new GatewayPredicate() {
            @Override
            public boolean test(ServerWebExchange serverWebExchange) {

                if (Objects.isNull(config.getUserType())) {
                    return false;
                }

                String userType = config.getUserType().toLowerCase();

                if (!USER_TYPE_MAP.containsKey(userType)) {
                    return false;
                }

                String userTypeInParam = serverWebExchange.getRequest()
                                                          .getQueryParams()
                                                          .getFirst(USER_TYPE);

                if (!StringUtils.hasText(userTypeInParam)) {
                    return false;
                }

                Integer priority = USER_TYPE_MAP.get(userType);
                Integer priorityInParam = USER_TYPE_MAP.get(userTypeInParam.toLowerCase());

                if (priorityInParam > priority) {
                    return false;
                }

                return true;
            }

            public Object getConfig () {
                return config;
            }

            public String toString () {
                return String.format("UserType: %s", config.getUserType());
            }
        };
    }

    public static class Config {
        private @NotEmpty String userType;

        public Config() {
        }

        public String getUserType() {
            return userType;
        }

        public void setUserType(String userType) {
            this.userType = userType;
        }
    }

}
