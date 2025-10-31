package n;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import n0.a;

/* compiled from: ActionMenuItem.java */
/* loaded from: classes.dex */
public final class a implements p0.b {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f23786a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f23787b;

    /* renamed from: c, reason: collision with root package name */
    public Intent f23788c;

    /* renamed from: d, reason: collision with root package name */
    public char f23789d;

    /* renamed from: f, reason: collision with root package name */
    public char f23791f;
    public Drawable h;

    /* renamed from: i, reason: collision with root package name */
    public final Context f23793i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f23794j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f23795k;

    /* renamed from: e, reason: collision with root package name */
    public int f23790e = 4096;

    /* renamed from: g, reason: collision with root package name */
    public int f23792g = 4096;

    /* renamed from: l, reason: collision with root package name */
    public ColorStateList f23796l = null;

    /* renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f23797m = null;

    /* renamed from: n, reason: collision with root package name */
    public boolean f23798n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f23799o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f23800p = 16;

    public a(Context context, CharSequence charSequence) {
        this.f23793i = context;
        this.f23786a = charSequence;
    }

    @Override // p0.b
    @NonNull
    public final p0.b a(v0.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // p0.b
    public final v0.b b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.h;
        if (drawable != null) {
            if (this.f23798n || this.f23799o) {
                this.h = drawable;
                Drawable mutate = drawable.mutate();
                this.h = mutate;
                if (this.f23798n) {
                    a.b.h(mutate, this.f23796l);
                }
                if (this.f23799o) {
                    a.b.i(this.h, this.f23797m);
                }
            }
        }
    }

    @Override // p0.b, android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // p0.b, android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p0.b, android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f23792g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f23791f;
    }

    @Override // p0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f23794j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.h;
    }

    @Override // p0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f23796l;
    }

    @Override // p0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f23797m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f23788c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f23790e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f23789d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f23786a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f23787b;
        if (charSequence == null) {
            return this.f23786a;
        }
        return charSequence;
    }

    @Override // p0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f23795k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // p0.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f23800p & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f23800p & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f23800p & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        if ((this.f23800p & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        this.f23791f = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f23800p = (z10 ? 1 : 0) | (this.f23800p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        int i10;
        int i11 = this.f23800p & (-3);
        if (z10) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        this.f23800p = i10 | i11;
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f23794j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        int i10;
        int i11 = this.f23800p & (-17);
        if (z10) {
            i10 = 16;
        } else {
            i10 = 0;
        }
        this.f23800p = i10 | i11;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.h = drawable;
        c();
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f23796l = colorStateList;
        this.f23798n = true;
        c();
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f23797m = mode;
        this.f23799o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f23788c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        this.f23789d = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f23789d = c10;
        this.f23791f = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f23786a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f23787b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f23795k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        int i10 = 8;
        int i11 = this.f23800p & 8;
        if (z10) {
            i10 = 0;
        }
        this.f23800p = i11 | i10;
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f23791f = Character.toLowerCase(c10);
        this.f23792g = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final p0.b setContentDescription(CharSequence charSequence) {
        this.f23794j = charSequence;
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setNumericShortcut(char c10, int i10) {
        this.f23789d = c10;
        this.f23790e = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f23786a = this.f23793i.getResources().getString(i10);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final p0.b setTooltipText(CharSequence charSequence) {
        this.f23795k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.h = j0.a.getDrawable(this.f23793i, i10);
        c();
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f23789d = c10;
        this.f23790e = KeyEvent.normalizeMetaState(i10);
        this.f23791f = Character.toLowerCase(c11);
        this.f23792g = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    public final void setShowAsAction(int i10) {
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setShowAsActionFlags(int i10) {
        return this;
    }
}
