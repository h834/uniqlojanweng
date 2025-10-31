package mt;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Segment.kt */
/* loaded from: classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final byte[] f23776a;

    /* renamed from: b, reason: collision with root package name */
    public int f23777b;

    /* renamed from: c, reason: collision with root package name */
    public int f23778c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23779d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23780e;

    /* renamed from: f, reason: collision with root package name */
    public y f23781f;

    /* renamed from: g, reason: collision with root package name */
    public y f23782g;

    public y() {
        this.f23776a = new byte[8192];
        this.f23780e = true;
        this.f23779d = false;
    }

    public final y a() {
        y yVar = this.f23781f;
        if (yVar == this) {
            yVar = null;
        }
        y yVar2 = this.f23782g;
        Intrinsics.c(yVar2);
        yVar2.f23781f = this.f23781f;
        y yVar3 = this.f23781f;
        Intrinsics.c(yVar3);
        yVar3.f23782g = this.f23782g;
        this.f23781f = null;
        this.f23782g = null;
        return yVar;
    }

    @NotNull
    public final void b(@NotNull y segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f23782g = this;
        segment.f23781f = this.f23781f;
        y yVar = this.f23781f;
        Intrinsics.c(yVar);
        yVar.f23782g = segment;
        this.f23781f = segment;
    }

    @NotNull
    public final y c() {
        this.f23779d = true;
        return new y(this.f23776a, this.f23777b, this.f23778c, true, false);
    }

    public final void d(@NotNull y sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (sink.f23780e) {
            int i11 = sink.f23778c;
            int i12 = i11 + i10;
            byte[] bArr = sink.f23776a;
            if (i12 > 8192) {
                if (!sink.f23779d) {
                    int i13 = sink.f23777b;
                    if (i12 - i13 <= 8192) {
                        zr.k.c(bArr, 0, bArr, i13, i11);
                        sink.f23778c -= sink.f23777b;
                        sink.f23777b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            int i14 = sink.f23778c;
            int i15 = this.f23777b;
            zr.k.c(this.f23776a, i14, bArr, i15, i15 + i10);
            sink.f23778c += i10;
            this.f23777b += i10;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }

    public y(@NotNull byte[] data, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f23776a = data;
        this.f23777b = i10;
        this.f23778c = i11;
        this.f23779d = z10;
        this.f23780e = z11;
    }
}
