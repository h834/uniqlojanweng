package ui;

import android.graphics.Rect;

/* compiled from: SourceData.java */
/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final n f32634a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32635b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32636c;

    /* renamed from: d, reason: collision with root package name */
    public Rect f32637d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f32638e;

    public s(byte[] bArr, int i10, int i11, int i12, int i13) {
        this.f32634a = new n(bArr, i10, i11);
        this.f32636c = i13;
        this.f32635b = i12;
        if (i10 * i11 <= bArr.length) {
            return;
        }
        StringBuilder j10 = androidx.activity.b.j("Image data does not match the resolution. ", i10, "x", i11, " > ");
        j10.append(bArr.length);
        throw new IllegalArgumentException(j10.toString());
    }
}
