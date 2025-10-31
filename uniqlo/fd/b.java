package fd;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: RightSheetDelegate.java */
/* loaded from: classes2.dex */
public final class b extends d {

    /* renamed from: a, reason: collision with root package name */
    public final SideSheetBehavior<? extends View> f13759a;

    public b(@NonNull SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f13759a = sideSheetBehavior;
    }

    @Override // fd.d
    public final int a(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // fd.d
    public final float b(int i10) {
        float f10 = this.f13759a.u;
        return (f10 - i10) / (f10 - d());
    }

    @Override // fd.d
    public final int c(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // fd.d
    public final int d() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f13759a;
        return Math.max(0, (sideSheetBehavior.u - sideSheetBehavior.f9417t) - sideSheetBehavior.f9419w);
    }

    @Override // fd.d
    public final int e() {
        return this.f13759a.u;
    }

    @Override // fd.d
    public final int f() {
        return this.f13759a.u;
    }

    @Override // fd.d
    public final int g() {
        return d();
    }

    @Override // fd.d
    public final <V extends View> int h(@NonNull V v4) {
        return v4.getLeft() - this.f13759a.f9419w;
    }

    @Override // fd.d
    public final int i(@NonNull CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // fd.d
    public final int j() {
        return 0;
    }

    @Override // fd.d
    public final boolean k(float f10) {
        if (f10 < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // fd.d
    public final boolean l(@NonNull View view) {
        if (view.getLeft() > (d() + this.f13759a.u) / 2) {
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
            this.f13759a.getClass();
            if (abs > HttpStatus.HTTP_INTERNAL_SERVER_ERROR) {
                return true;
            }
        }
        return false;
    }

    @Override // fd.d
    public final boolean n(@NonNull View view, float f10) {
        if (Math.abs((f10 * this.f13759a.f9416s) + view.getRight()) > 0.5f) {
            return true;
        }
        return false;
    }

    @Override // fd.d
    public final void o(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.rightMargin = i10;
    }

    @Override // fd.d
    public final void p(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int i12 = this.f13759a.u;
        if (i10 <= i12) {
            marginLayoutParams.rightMargin = i12 - i10;
        }
    }
}
