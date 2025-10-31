package okhttp3.internal.tls;

import java.security.cert.X509Certificate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrustRootIndex.kt */
@Metadata
/* loaded from: classes2.dex */
public interface TrustRootIndex {
    X509Certificate a(@NotNull X509Certificate x509Certificate);
}
