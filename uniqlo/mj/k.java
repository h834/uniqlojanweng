package mj;

import i1.i;

/* compiled from: OnTextChanged.java */
/* loaded from: classes2.dex */
public final class k implements i.c {

    /* renamed from: a, reason: collision with root package name */
    public final a f23238a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23239b;

    /* compiled from: OnTextChanged.java */
    /* loaded from: classes2.dex */
    public interface a {
        void e(int i10, CharSequence charSequence);
    }

    public k(a aVar, int i10) {
        this.f23238a = aVar;
        this.f23239b = i10;
    }

    @Override // i1.i.c
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f23238a.e(this.f23239b, charSequence);
    }
}
