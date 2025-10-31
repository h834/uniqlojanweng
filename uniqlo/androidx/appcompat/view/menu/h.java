package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import n0.a;
import v0.b;

/* compiled from: MenuItemImpl.java */
/* loaded from: classes.dex */
public final class h implements p0.b {
    public v0.b A;
    public MenuItem.OnActionExpandListener B;

    /* renamed from: a, reason: collision with root package name */
    public final int f2239a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2240b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2241c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2242d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f2243e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f2244f;

    /* renamed from: g, reason: collision with root package name */
    public Intent f2245g;
    public char h;

    /* renamed from: j, reason: collision with root package name */
    public char f2247j;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f2249l;

    /* renamed from: n, reason: collision with root package name */
    public final f f2251n;

    /* renamed from: o, reason: collision with root package name */
    public m f2252o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f2253p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f2254q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f2255r;

    /* renamed from: y, reason: collision with root package name */
    public int f2261y;

    /* renamed from: z, reason: collision with root package name */
    public View f2262z;

    /* renamed from: i, reason: collision with root package name */
    public int f2246i = 4096;

    /* renamed from: k, reason: collision with root package name */
    public int f2248k = 4096;

    /* renamed from: m, reason: collision with root package name */
    public int f2250m = 0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f2256s = null;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f2257t = null;
    public boolean u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2258v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2259w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f2260x = 16;
    public boolean C = false;

    /* compiled from: MenuItemImpl.java */
    /* loaded from: classes.dex */
    public class a implements b.a {
        public a() {
        }
    }

    public h(f fVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f2251n = fVar;
        this.f2239a = i11;
        this.f2240b = i10;
        this.f2241c = i12;
        this.f2242d = i13;
        this.f2243e = charSequence;
        this.f2261y = i14;
    }

    public static void c(int i10, int i11, String str, StringBuilder sb2) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    @Override // p0.b
    @NonNull
    public final p0.b a(v0.b bVar) {
        v0.b bVar2 = this.A;
        if (bVar2 != null) {
            bVar2.f32831a = null;
        }
        this.f2262z = null;
        this.A = bVar;
        this.f2251n.p(true);
        v0.b bVar3 = this.A;
        if (bVar3 != null) {
            bVar3.h(new a());
        }
        return this;
    }

    @Override // p0.b
    public final v0.b b() {
        return this.A;
    }

    @Override // p0.b, android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f2261y & 8) == 0) {
            return false;
        }
        if (this.f2262z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.f2251n.d(this);
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f2259w && (this.u || this.f2258v)) {
            drawable = drawable.mutate();
            if (this.u) {
                a.b.h(drawable, this.f2256s);
            }
            if (this.f2258v) {
                a.b.i(drawable, this.f2257t);
            }
            this.f2259w = false;
        }
        return drawable;
    }

    public final boolean e() {
        v0.b bVar;
        if ((this.f2261y & 8) == 0) {
            return false;
        }
        if (this.f2262z == null && (bVar = this.A) != null) {
            this.f2262z = bVar.d(this);
        }
        if (this.f2262z == null) {
            return false;
        }
        return true;
    }

    @Override // p0.b, android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionExpand(this)) {
            return false;
        }
        return this.f2251n.f(this);
    }

    public final void f(boolean z10) {
        if (z10) {
            this.f2260x |= 32;
        } else {
            this.f2260x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p0.b, android.view.MenuItem
    public final View getActionView() {
        View view = this.f2262z;
        if (view != null) {
            return view;
        }
        v0.b bVar = this.A;
        if (bVar != null) {
            View d5 = bVar.d(this);
            this.f2262z = d5;
            return d5;
        }
        return null;
    }

    @Override // p0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f2248k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f2247j;
    }

    @Override // p0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f2254q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f2240b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f2249l;
        if (drawable != null) {
            return d(drawable);
        }
        int i10 = this.f2250m;
        if (i10 != 0) {
            Drawable a10 = j.a.a(this.f2251n.f2214a, i10);
            this.f2250m = 0;
            this.f2249l = a10;
            return d(a10);
        }
        return null;
    }

    @Override // p0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f2256s;
    }

    @Override // p0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f2257t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f2245g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f2239a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f2246i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f2241c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f2252o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.f2243e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2244f;
        if (charSequence == null) {
            return this.f2243e;
        }
        return charSequence;
    }

    @Override // p0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f2255r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        if (this.f2252o != null) {
            return true;
        }
        return false;
    }

    @Override // p0.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f2260x & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f2260x & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f2260x & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        v0.b bVar = this.A;
        if (bVar != null && bVar.g()) {
            if ((this.f2260x & 8) == 0 && this.A.b()) {
                return true;
            }
            return false;
        }
        if ((this.f2260x & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(View view) {
        int i10;
        this.f2262z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i10 = this.f2239a) > 0) {
            view.setId(i10);
        }
        f fVar = this.f2251n;
        fVar.f2223k = true;
        fVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        if (this.f2247j == c10) {
            return this;
        }
        this.f2247j = Character.toLowerCase(c10);
        this.f2251n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        int i10 = this.f2260x;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f2260x = i11;
        if (i10 != i11) {
            this.f2251n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        boolean z11;
        int i10;
        int i11 = this.f2260x;
        int i12 = i11 & 4;
        f fVar = this.f2251n;
        int i13 = 2;
        if (i12 != 0) {
            fVar.getClass();
            ArrayList<h> arrayList = fVar.f2219f;
            int size = arrayList.size();
            fVar.w();
            for (int i14 = 0; i14 < size; i14++) {
                h hVar = arrayList.get(i14);
                if (hVar.f2240b == this.f2240b) {
                    boolean z12 = true;
                    if ((hVar.f2260x & 4) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11 && hVar.isCheckable()) {
                        if (hVar != this) {
                            z12 = false;
                        }
                        int i15 = hVar.f2260x;
                        int i16 = i15 & (-3);
                        if (z12) {
                            i10 = 2;
                        } else {
                            i10 = 0;
                        }
                        int i17 = i10 | i16;
                        hVar.f2260x = i17;
                        if (i15 != i17) {
                            hVar.f2251n.p(false);
                        }
                    }
                }
            }
            fVar.v();
        } else {
            int i18 = i11 & (-3);
            if (!z10) {
                i13 = 0;
            }
            int i19 = i13 | i18;
            this.f2260x = i19;
            if (i11 != i19) {
                fVar.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f2260x |= 16;
        } else {
            this.f2260x &= -17;
        }
        this.f2251n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f2250m = 0;
        this.f2249l = drawable;
        this.f2259w = true;
        this.f2251n.p(false);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f2256s = colorStateList;
        this.u = true;
        this.f2259w = true;
        this.f2251n.p(false);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f2257t = mode;
        this.f2258v = true;
        this.f2259w = true;
        this.f2251n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f2245g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        if (this.h == c10) {
            return this;
        }
        this.h = c10;
        this.f2251n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2253p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.h = c10;
        this.f2247j = Character.toLowerCase(c11);
        this.f2251n.p(false);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f2261y = i10;
        f fVar = this.f2251n;
        fVar.f2223k = true;
        fVar.p(true);
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f2243e = charSequence;
        this.f2251n.p(false);
        m mVar = this.f2252o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2244f = charSequence;
        this.f2251n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        int i10;
        int i11 = this.f2260x;
        int i12 = i11 & (-9);
        boolean z11 = false;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        int i13 = i10 | i12;
        this.f2260x = i13;
        if (i11 != i13) {
            z11 = true;
        }
        if (z11) {
            f fVar = this.f2251n;
            fVar.h = true;
            fVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f2243e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final p0.b setContentDescription(CharSequence charSequence) {
        this.f2254q = charSequence;
        this.f2251n.p(false);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final p0.b setTooltipText(CharSequence charSequence) {
        this.f2255r = charSequence;
        this.f2251n.p(false);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f2247j == c10 && this.f2248k == i10) {
            return this;
        }
        this.f2247j = Character.toLowerCase(c10);
        this.f2248k = KeyEvent.normalizeMetaState(i10);
        this.f2251n.p(false);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setNumericShortcut(char c10, int i10) {
        if (this.h == c10 && this.f2246i == i10) {
            return this;
        }
        this.h = c10;
        this.f2246i = KeyEvent.normalizeMetaState(i10);
        this.f2251n.p(false);
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.h = c10;
        this.f2246i = KeyEvent.normalizeMetaState(i10);
        this.f2247j = Character.toLowerCase(c11);
        this.f2248k = KeyEvent.normalizeMetaState(i11);
        this.f2251n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f2249l = null;
        this.f2250m = i10;
        this.f2259w = true;
        this.f2251n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.f2251n.f2214a.getString(i10));
        return this;
    }

    @Override // p0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(int i10) {
        int i11;
        f fVar = this.f2251n;
        Context context = fVar.f2214a;
        View inflate = LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false);
        this.f2262z = inflate;
        this.A = null;
        if (inflate != null && inflate.getId() == -1 && (i11 = this.f2239a) > 0) {
            inflate.setId(i11);
        }
        fVar.f2223k = true;
        fVar.p(true);
        return this;
    }
}
