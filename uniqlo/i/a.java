package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import i.g;

/* compiled from: ActionBar.java */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: ActionBar.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c(boolean z10);

    public abstract int d();

    public abstract Context e();

    public boolean f() {
        return false;
    }

    public abstract void g();

    public abstract boolean i(int i10, KeyEvent keyEvent);

    public boolean j(KeyEvent keyEvent) {
        return false;
    }

    public boolean k() {
        return false;
    }

    public abstract void l(boolean z10);

    public abstract void m(boolean z10);

    public abstract void n();

    public abstract void o(boolean z10);

    public abstract void p(String str);

    public abstract void q(CharSequence charSequence);

    public m.a r(g.e eVar) {
        return null;
    }

    /* compiled from: ActionBar.java */
    /* renamed from: i.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0229a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f16588a;

        public C0229a(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16588a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mp.t.B);
            this.f16588a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0229a() {
            super(-2, -2);
            this.f16588a = 8388627;
        }

        public C0229a(C0229a c0229a) {
            super((ViewGroup.MarginLayoutParams) c0229a);
            this.f16588a = 0;
            this.f16588a = c0229a.f16588a;
        }

        public C0229a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16588a = 0;
        }
    }

    public void h() {
    }
}
