package n7;

import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut.f;
import ut.y;
import wq.p;

/* compiled from: AffiliateRemote.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f24281a;

    /* compiled from: AffiliateRemote.kt */
    @Metadata
    /* loaded from: classes.dex */
    public interface a {
        @NotNull
        @f
        p<SPAResponseT<String>> a(@y @NotNull String str);
    }

    public c(@NotNull a api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.f24281a = api;
    }
}
