package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.k;
import org.jetbrains.annotations.NotNull;

/* compiled from: Header.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Header {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final k f26401d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final k f26402e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final k f26403f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final k f26404g;

    @NotNull
    public static final k h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final k f26405i;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f26406a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k f26407b;

    /* renamed from: c, reason: collision with root package name */
    public final int f26408c;

    /* compiled from: Header.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
        k kVar = k.f23745d;
        f26401d = k.a.c(":");
        f26402e = k.a.c(":status");
        f26403f = k.a.c(":method");
        f26404g = k.a.c(":path");
        h = k.a.c(":scheme");
        f26405i = k.a.c(":authority");
    }

    public Header(@NotNull k name, @NotNull k value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f26406a = name;
        this.f26407b = value;
        this.f26408c = value.i() + name.i() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        if (Intrinsics.a(this.f26406a, header.f26406a) && Intrinsics.a(this.f26407b, header.f26407b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26407b.hashCode() + (this.f26406a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return this.f26406a.s() + ": " + this.f26407b.s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(@NotNull String name, @NotNull String value) {
        this(k.a.c(name), k.a.c(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        k kVar = k.f23745d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(@NotNull k name, @NotNull String value) {
        this(name, k.a.c(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        k kVar = k.f23745d;
    }
}
