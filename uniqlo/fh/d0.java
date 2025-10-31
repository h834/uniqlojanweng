package fh;

import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionGenerator.kt */
/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final l0 f13878a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function0<UUID> f13879b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13880c;

    /* renamed from: d, reason: collision with root package name */
    public int f13881d;

    /* renamed from: e, reason: collision with root package name */
    public w f13882e;

    public d0() {
        throw null;
    }

    public d0(int i10) {
        m0 timeProvider = m0.f13929a;
        c0 uuidGenerator = c0.f13870q;
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(uuidGenerator, "uuidGenerator");
        this.f13878a = timeProvider;
        this.f13879b = uuidGenerator;
        this.f13880c = a();
        this.f13881d = -1;
    }

    public final String a() {
        String uuid = this.f13879b.invoke().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "uuidGenerator().toString()");
        String lowerCase = kotlin.text.n.n(uuid, "-", "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @NotNull
    public final w b() {
        w wVar = this.f13882e;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.k("currentSession");
        throw null;
    }
}
