package com.jingdianjichi.auth.domain.convert;

import com.jingdianjichi.auth.domain.entity.AuthRoleBO;
import com.jingdianjichi.auth.infra.basic.entity.AuthRole;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-12-24T18:00:22+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 1.8.0_372 (Amazon.com Inc.)"
)
public class AuthRoleBOConverterImpl implements AuthRoleBOConverter {

    @Override
    public AuthRole convertBOToEntity(AuthRoleBO authRoleBO) {
        if ( authRoleBO == null ) {
            return null;
        }

        AuthRole authRole = new AuthRole();

        authRole.setId( authRoleBO.getId() );
        authRole.setRoleName( authRoleBO.getRoleName() );
        authRole.setRoleKey( authRoleBO.getRoleKey() );
        authRole.setCreatedBy( authRoleBO.getCreatedBy() );
        authRole.setCreatedTime( authRoleBO.getCreatedTime() );
        authRole.setUpdateBy( authRoleBO.getUpdateBy() );
        authRole.setUpdateTime( authRoleBO.getUpdateTime() );
        authRole.setIsDeleted( authRoleBO.getIsDeleted() );

        return authRole;
    }

    @Override
    public AuthRoleBO convertEntityToBO(AuthRole authRole) {
        if ( authRole == null ) {
            return null;
        }

        AuthRoleBO authRoleBO = new AuthRoleBO();

        authRoleBO.setId( authRole.getId() );
        authRoleBO.setRoleName( authRole.getRoleName() );
        authRoleBO.setRoleKey( authRole.getRoleKey() );
        authRoleBO.setCreatedBy( authRole.getCreatedBy() );
        authRoleBO.setCreatedTime( authRole.getCreatedTime() );
        authRoleBO.setUpdateBy( authRole.getUpdateBy() );
        authRoleBO.setUpdateTime( authRole.getUpdateTime() );
        authRoleBO.setIsDeleted( authRole.getIsDeleted() );

        return authRoleBO;
    }

    @Override
    public List<AuthRoleBO> convertEntityToBO(List<AuthRole> authUserList) {
        if ( authUserList == null ) {
            return null;
        }

        List<AuthRoleBO> list = new ArrayList<AuthRoleBO>( authUserList.size() );
        for ( AuthRole authRole : authUserList ) {
            list.add( convertEntityToBO( authRole ) );
        }

        return list;
    }
}
