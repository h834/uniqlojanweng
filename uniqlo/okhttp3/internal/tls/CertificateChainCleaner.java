package okhttp3.internal.tls;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CertificateChainCleaner.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class CertificateChainCleaner {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f26624a = new Companion(0);

    /* compiled from: CertificateChainCleaner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    @NotNull
    public abstract List a(@NotNull String str, @NotNull List list);
}
