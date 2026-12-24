package devPilot.backend.entity;

import java.util.UUID;

import org.intellij.lang.annotations.JdkConstants.TabLayoutPolicy;
import org.stringtemplate.v4.compiler.CodeGenerator.primary_return;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "github_id", unique = true, nullable = false)
    private Long githubId;

    @Column(name = "github_Username", nullable = false, length = 100)
    private String githubUsername;

    @Column(name = "display_name", nullable = false, length = 200
    )
    private String displayName;

    @Column(name = "avatar_Url", length = 500)
    private String avatarUrl;

    @Column(name = "access_Token", nullable = false, columnDefinition = "TEXT")
    private String accessToken;

    @Column(name = "token_Scopes", length = 500)
    private String tokenScopes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate(){
        if(createdAt==null){
            createdAt = Instant.now();
        }
    }


     


     
}
