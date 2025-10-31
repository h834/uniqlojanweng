package zc;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.k;
import w0.f;

/* compiled from: NavigationBarMenuView.java */
/* loaded from: classes2.dex */
public abstract class b extends ViewGroup implements k {
    public f A;

    /* renamed from: a, reason: collision with root package name */
    public int f38293a;

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f38294b;

    /* renamed from: c, reason: collision with root package name */
    public int f38295c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f38296d;

    /* renamed from: e, reason: collision with root package name */
    public int f38297e;

    /* renamed from: f, reason: collision with root package name */
    public int f38298f;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f38299i;

    /* renamed from: p, reason: collision with root package name */
    public ColorStateList f38300p;

    /* renamed from: q, reason: collision with root package name */
    public int f38301q;

    /* renamed from: r, reason: collision with root package name */
    public int f38302r;

    /* renamed from: s, reason: collision with root package name */
    public int f38303s;

    /* renamed from: t, reason: collision with root package name */
    public int f38304t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f38305v;

    /* renamed from: w, reason: collision with root package name */
    public int f38306w;

    /* renamed from: x, reason: collision with root package name */
    public int f38307x;

    /* renamed from: y, reason: collision with root package name */
    public ed.k f38308y;

    /* renamed from: z, reason: collision with root package name */
    public ColorStateList f38309z;

    private a getNewItem() {
        throw null;
    }

    private void setBadgeIfNeeded(@NonNull a aVar) {
        boolean z10;
        if (aVar.getId() != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
        } else {
            throw null;
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public final void b(@NonNull f fVar) {
        this.A = fVar;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f38304t;
    }

    public SparseArray<gc.a> getBadgeDrawables() {
        return null;
    }

    public ColorStateList getIconTintList() {
        return this.f38294b;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f38309z;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.u;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f38306w;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f38307x;
    }

    public ed.k getItemActiveIndicatorShapeAppearance() {
        return this.f38308y;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f38305v;
    }

    public Drawable getItemBackground() {
        return this.f38299i;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f38301q;
    }

    public int getItemIconSize() {
        return this.f38295c;
    }

    public int getItemPaddingBottom() {
        return this.f38303s;
    }

    public int getItemPaddingTop() {
        return this.f38302r;
    }

    public ColorStateList getItemRippleColor() {
        return this.f38300p;
    }

    public int getItemTextAppearanceActive() {
        return this.f38298f;
    }

    public int getItemTextAppearanceInactive() {
        return this.f38297e;
    }

    public ColorStateList getItemTextColor() {
        return this.f38296d;
    }

    public int getLabelVisibilityMode() {
        return this.f38293a;
    }

    public f getMenu() {
        return this.A;
    }

    public int getSelectedItemId() {
        return 0;
    }

    public int getSelectedItemPosition() {
        return 0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) f.b.a(1, this.A.l().size(), 1).f33723a);
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        this.f38304t = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f38294b = colorStateList;
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f38309z = colorStateList;
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.u = z10;
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f38306w = i10;
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f38307x = i10;
    }

    public void setItemActiveIndicatorShapeAppearance(ed.k kVar) {
        this.f38308y = kVar;
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f38305v = i10;
    }

    public void setItemBackground(Drawable drawable) {
        this.f38299i = drawable;
    }

    public void setItemBackgroundRes(int i10) {
        this.f38301q = i10;
    }

    public void setItemIconSize(int i10) {
        this.f38295c = i10;
    }

    public void setItemPaddingBottom(int i10) {
        this.f38303s = i10;
    }

    public void setItemPaddingTop(int i10) {
        this.f38302r = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f38300p = colorStateList;
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f38298f = i10;
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f38297e = i10;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f38296d = colorStateList;
    }

    public void setLabelVisibilityMode(int i10) {
        this.f38293a = i10;
    }

    public void setItemActiveIndicatorResizeable(boolean z10) {
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
    }

    public void setPresenter(@NonNull c cVar) {
    }
}
