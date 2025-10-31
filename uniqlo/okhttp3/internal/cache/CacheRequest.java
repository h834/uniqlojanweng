package okhttp3.internal.cache;

import kotlin.Metadata;
import okhttp3.Cache;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheRequest.kt */
@Metadata
/* loaded from: classes2.dex */
public interface CacheRequest {
    void abort();

    @NotNull
    Cache.RealCacheRequest.AnonymousClass1 body();
}
