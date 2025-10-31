package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class u1 extends m {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31097c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f31098d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f31099e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f31100f;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f31101i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(Boolean bool, Boolean bool2, Boolean bool3, @NotNull String scheme, @NotNull String title) {
        super(null);
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(title, "title");
        this.f31097c = scheme;
        this.f31098d = bool;
        this.f31099e = bool2;
        this.f31100f = title;
        this.f31101i = bool3;
    }
}
