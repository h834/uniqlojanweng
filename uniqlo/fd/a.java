package fd;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: LeftSheetDelegate.java */
/* loaded from: classes2.dex */
public final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    public final SideSheetBehavior<? extends View> f13758a;

    public a(@NonNull SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f13758a = sideSheetBehavior;
    }

    @Override // fd.d
    public final int a(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // fd.d
    public final float b(int i10) {
        float e10 = e();
        return (i10 - e10) / (d() - e10);
    }

    @Override // fd.d
    public final int c(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // fd.d
    public final int d() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f13758a;
        return Math.max(0, sideSheetBehavior.f9418v + sideSheetBehavior.f9419w);
    }

    @Override // fd.d
    public final int e() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f13758a;
        return (-sideSheetBehavior.f9417t) - sideSheetBehavior.f9419w;
    }

    @Override // fd.d
    public final int f() {
        return this.f13758a.f9419w;
    }

    @Override // fd.d
    public final int g() {
        return -this.f13758a.f9417t;
    }

    @Override // fd.d
    public final <V extends View> int h(@NonNull V v4) {
        return v4.getRight() + this.f13758a.f9419w;
    }

    @Override // fd.d
    public final int i(@NonNull CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // fd.d
    public final int j() {
        return 1;
    }

    @Override // fd.d
    public final boolean k(float f10) {
        if (f10 > 0.0f) {
            return true;
        }
        return false;
    }

    @Override // fd.d
    public final boolean l(@NonNull View view) {
        if (view.getRight() < (d() - e()) / 2) {
            return true;
        }
        return false;
    }

    @Override // fd.d
    public final boolean m(float f10, float f11) {
        boolean z10;
        if (Math.abs(f10) > Math.abs(f11)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            float abs = Math.abs(f10);
            this.f13758a.getClass();
            if (abs > HttpStatus.HTTP_INTERNAL_SERVER_ERROR) {
                return true;
            }
        }
        return false;
    }

    @Override // fd.d
    public final boolean n(@NonNull View view, float f10) {
        if (Math.abs((f10 * this.f13758a.f9416s) + view.getLeft()) > 0.5f) {
            return true;
        }
        return false;
    }

    @Override // fd.d
    public final void o(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.leftMargin = i10;
    }

    @Override // fd.d
    public final void p(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f13758a.u) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}
