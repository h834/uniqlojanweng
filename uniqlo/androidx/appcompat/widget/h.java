package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import n0.a;

/* compiled from: AppCompatCompoundButtonHelper.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final CompoundButton f2576a;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f2577b = null;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f2578c = null;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2579d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2580e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2581f;

    public h(@NonNull CompoundButton compoundButton) {
        this.f2576a = compoundButton;
    }

    public final void a() {
        CompoundButton compoundButton = this.f2576a;
        Drawable a10 = z0.c.a(compoundButton);
        if (a10 != null) {
            if (this.f2579d || this.f2580e) {
                Drawable mutate = a10.mutate();
                if (this.f2579d) {
                    a.b.h(mutate, this.f2577b);
                }
                if (this.f2580e) {
                    a.b.i(mutate, this.f2578c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: all -> 0x0072, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0019, B:5:0x0020, B:8:0x0026, B:10:0x0035, B:12:0x003b, B:14:0x0041, B:15:0x004c, B:17:0x0053, B:18:0x005a, B:20:0x0061), top: B:2:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:3:0x0019, B:5:0x0020, B:8:0x0026, B:10:0x0035, B:12:0x003b, B:14:0x0041, B:15:0x004c, B:17:0x0053, B:18:0x005a, B:20:0x0061), top: B:2:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(AttributeSet attributeSet, int i10) {
        int i11;
        int i12;
        CompoundButton compoundButton = this.f2576a;
        Context context = compoundButton.getContext();
        int[] iArr = mp.t.M;
        z0 m4 = z0.m(context, attributeSet, iArr, i10);
        v0.e0.l(compoundButton, compoundButton.getContext(), iArr, attributeSet, m4.f2766b, i10);
        boolean z10 = true;
        try {
            if (m4.l(1) && (i12 = m4.i(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(j.a.a(compoundButton.getContext(), i12));
                } catch (Resources.NotFoundException unused) {
                }
                if (!z10 && m4.l(0) && (i11 = m4.i(0, 0)) != 0) {
                    compoundButton.setButtonDrawable(j.a.a(compoundButton.getContext(), i11));
                }
                if (m4.l(2)) {
                    z0.b.c(compoundButton, m4.b(2));
                }
                if (m4.l(3)) {
                    z0.b.d(compoundButton, g0.c(m4.h(3, -1), null));
                }
            }
            z10 = false;
            if (!z10) {
                compoundButton.setButtonDrawable(j.a.a(compoundButton.getContext(), i11));
            }
            if (m4.l(2)) {
            }
            if (m4.l(3)) {
            }
        } finally {
            m4.n();
        }
    }
}
