package e7;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import h7.k;

/* compiled from: CustomTarget.java */
/* loaded from: classes.dex */
public abstract class c<T> implements h<T> {

    /* renamed from: a, reason: collision with root package name */
    public final int f12556a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12557b;

    /* renamed from: c, reason: collision with root package name */
    public d7.b f12558c;

    public c() {
        if (k.g(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            this.f12556a = Integer.MIN_VALUE;
            this.f12557b = Integer.MIN_VALUE;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
    }

    @Override // e7.h
    public final void e(@NonNull g gVar) {
        gVar.a(this.f12556a, this.f12557b);
    }

    @Override // e7.h
    public final d7.b i() {
        return this.f12558c;
    }

    @Override // e7.h
    public final void k(d7.g gVar) {
        this.f12558c = gVar;
    }

    @Override // a7.i
    public final void a() {
    }

    @Override // a7.i
    public final void c() {
    }

    @Override // a7.i
    public final void g() {
    }

    @Override // e7.h
    public final void b(@NonNull g gVar) {
    }

    @Override // e7.h
    public void f(Drawable drawable) {
    }

    @Override // e7.h
    public final void h(Drawable drawable) {
    }
}
