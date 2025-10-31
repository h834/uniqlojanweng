package xc;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import v0.u;
import v0.v0;
import xc.p;

/* compiled from: ViewUtils.java */
/* loaded from: classes2.dex */
public final class n implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p.a f35325a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p.b f35326b;

    public n(jc.b bVar, p.b bVar2) {
        this.f35325a = bVar;
        this.f35326b = bVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    @Override // v0.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v0 b(View view, v0 v0Var) {
        boolean z10;
        boolean z11;
        int i10;
        p.b bVar = this.f35326b;
        int i11 = bVar.f35327a;
        jc.b bVar2 = (jc.b) this.f35325a;
        bVar2.getClass();
        m0.b a10 = v0Var.a(7);
        m0.b a11 = v0Var.a(32);
        int i12 = a10.f23015b;
        BottomSheetBehavior bottomSheetBehavior = bVar2.f17899b;
        bottomSheetBehavior.E = i12;
        boolean b9 = p.b(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z12 = bottomSheetBehavior.f9055w;
        if (z12) {
            int b10 = v0Var.b();
            bottomSheetBehavior.D = b10;
            paddingBottom = b10 + bVar.f35329c;
        }
        int i13 = bVar.f35328b;
        boolean z13 = bottomSheetBehavior.f9056x;
        int i14 = a10.f23014a;
        if (z13) {
            if (b9) {
                i10 = i13;
            } else {
                i10 = i11;
            }
            paddingLeft = i10 + i14;
        }
        boolean z14 = bottomSheetBehavior.f9057y;
        int i15 = a10.f23016c;
        if (z14) {
            if (!b9) {
                i11 = i13;
            }
            paddingRight = i11 + i15;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z15 = true;
        if (bottomSheetBehavior.A && marginLayoutParams.leftMargin != i14) {
            marginLayoutParams.leftMargin = i14;
            z10 = true;
        } else {
            z10 = false;
        }
        if (bottomSheetBehavior.B && marginLayoutParams.rightMargin != i15) {
            marginLayoutParams.rightMargin = i15;
            z10 = true;
        }
        if (bottomSheetBehavior.C) {
            int i16 = marginLayoutParams.topMargin;
            int i17 = a10.f23015b;
            if (i16 != i17) {
                marginLayoutParams.topMargin = i17;
                if (z15) {
                    view.setLayoutParams(marginLayoutParams);
                }
                view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                z11 = bVar2.f17898a;
                if (z11) {
                    bottomSheetBehavior.u = a11.f23017d;
                }
                if (!z12 || z11) {
                    bottomSheetBehavior.R();
                }
                return v0Var;
            }
        }
        z15 = z10;
        if (z15) {
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        z11 = bVar2.f17898a;
        if (z11) {
        }
        if (!z12) {
        }
        bottomSheetBehavior.R();
        return v0Var;
    }
}
