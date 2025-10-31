package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import v0.h0;

/* compiled from: MenuBuilder.java */
/* loaded from: classes.dex */
public class f implements p0.a {

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f2213y = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    public final Context f2214a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f2215b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2216c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2217d;

    /* renamed from: e, reason: collision with root package name */
    public a f2218e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList<h> f2219f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList<h> f2220g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList<h> f2221i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList<h> f2222j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2223k;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f2225m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f2226n;

    /* renamed from: o, reason: collision with root package name */
    public View f2227o;

    /* renamed from: v, reason: collision with root package name */
    public h f2233v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f2235x;

    /* renamed from: l, reason: collision with root package name */
    public int f2224l = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2228p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2229q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2230r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2231s = false;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<h> f2232t = new ArrayList<>();
    public final CopyOnWriteArrayList<WeakReference<j>> u = new CopyOnWriteArrayList<>();

    /* renamed from: w, reason: collision with root package name */
    public boolean f2234w = false;

    /* compiled from: MenuBuilder.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(@NonNull f fVar, @NonNull MenuItem menuItem);

        void b(@NonNull f fVar);
    }

    /* compiled from: MenuBuilder.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(h hVar);
    }

    public f(Context context) {
        boolean z10 = false;
        this.f2214a = context;
        Resources resources = context.getResources();
        this.f2215b = resources;
        this.f2219f = new ArrayList<>();
        this.f2220g = new ArrayList<>();
        this.h = true;
        this.f2221i = new ArrayList<>();
        this.f2222j = new ArrayList<>();
        this.f2223k = true;
        if (resources.getConfiguration().keyboard != 1 && h0.b(ViewConfiguration.get(context))) {
            z10 = true;
        }
        this.f2217d = z10;
    }

    public final h a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int i14 = ((-65536) & i12) >> 16;
        if (i14 >= 0 && i14 < 6) {
            int i15 = (f2213y[i14] << 16) | (65535 & i12);
            h hVar = new h(this, i10, i11, i12, i15, charSequence, this.f2224l);
            ArrayList<h> arrayList = this.f2219f;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    if (arrayList.get(size).f2242d <= i15) {
                        i13 = size + 1;
                        break;
                    }
                } else {
                    i13 = 0;
                    break;
                }
            }
            arrayList.add(i13, hVar);
            p(true);
            return hVar;
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        Intent intent2;
        int i15;
        PackageManager packageManager = this.f2214a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        if (queryIntentActivityOptions != null) {
            i14 = queryIntentActivityOptions.size();
        } else {
            i14 = 0;
        }
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i16 = 0; i16 < i14; i16++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            if (i17 < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[i17];
            }
            Intent intent3 = new Intent(intent2);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent3.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            h a10 = a(i10, i11, i12, resolveInfo.loadLabel(packageManager));
            a10.setIcon(resolveInfo.loadIcon(packageManager));
            a10.f2245g = intent3;
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = a10;
            }
        }
        return i14;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(j jVar, Context context) {
        this.u.add(new WeakReference<>(jVar));
        jVar.g(context, this);
        this.f2223k = true;
    }

    public final void c(boolean z10) {
        if (this.f2231s) {
            return;
        }
        this.f2231s = true;
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.u;
        Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference<j> next = it.next();
            j jVar = next.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(next);
            } else {
                jVar.c(this, z10);
            }
        }
        this.f2231s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        h hVar = this.f2233v;
        if (hVar != null) {
            d(hVar);
        }
        this.f2219f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f2226n = null;
        this.f2225m = null;
        this.f2227o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(h hVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.u;
        boolean z10 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f2233v == hVar) {
            w();
            Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference<j> next = it.next();
                j jVar = next.get();
                if (jVar == null) {
                    copyOnWriteArrayList.remove(next);
                } else {
                    z10 = jVar.f(hVar);
                    if (z10) {
                        break;
                    }
                }
            }
            v();
            if (z10) {
                this.f2233v = null;
            }
        }
        return z10;
    }

    public boolean e(@NonNull f fVar, @NonNull MenuItem menuItem) {
        a aVar = this.f2218e;
        if (aVar != null && aVar.a(fVar, menuItem)) {
            return true;
        }
        return false;
    }

    public boolean f(h hVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.u;
        boolean z10 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference<j> next = it.next();
            j jVar = next.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(next);
            } else {
                z10 = jVar.k(hVar);
                if (z10) {
                    break;
                }
            }
        }
        v();
        if (z10) {
            this.f2233v = hVar;
        }
        return z10;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        MenuItem findItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = this.f2219f.get(i11);
            if (hVar.f2239a == i10) {
                return hVar;
            }
            if (hVar.hasSubMenu() && (findItem = hVar.f2252o.findItem(i10)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final h g(int i10, KeyEvent keyEvent) {
        char c10;
        ArrayList<h> arrayList = this.f2232t;
        arrayList.clear();
        h(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean n10 = n();
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = arrayList.get(i11);
            if (n10) {
                c10 = hVar.f2247j;
            } else {
                c10 = hVar.h;
            }
            char[] cArr = keyData.meta;
            if ((c10 == cArr[0] && (metaState & 2) == 0) || ((c10 == cArr[2] && (metaState & 2) != 0) || (n10 && c10 == '\b' && i10 == 67))) {
                return hVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return this.f2219f.get(i10);
    }

    public final void h(ArrayList arrayList, int i10, KeyEvent keyEvent) {
        char c10;
        int i11;
        boolean z10;
        boolean n10 = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (!keyEvent.getKeyData(keyData) && i10 != 67) {
            return;
        }
        ArrayList<h> arrayList2 = this.f2219f;
        int size = arrayList2.size();
        for (int i12 = 0; i12 < size; i12++) {
            h hVar = arrayList2.get(i12);
            if (hVar.hasSubMenu()) {
                hVar.f2252o.h(arrayList, i10, keyEvent);
            }
            if (n10) {
                c10 = hVar.f2247j;
            } else {
                c10 = hVar.h;
            }
            if (n10) {
                i11 = hVar.f2248k;
            } else {
                i11 = hVar.f2246i;
            }
            if ((modifiers & 69647) == (i11 & 69647)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && c10 != 0) {
                char[] cArr = keyData.meta;
                if (c10 != cArr[0] && c10 != cArr[2]) {
                    if (n10 && c10 == '\b') {
                        if (i10 != 67) {
                        }
                    }
                }
                if (hVar.isEnabled()) {
                    arrayList.add(hVar);
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f2235x) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f2219f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        boolean z10;
        ArrayList<h> l10 = l();
        if (!this.f2223k) {
            return;
        }
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.u;
        Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            WeakReference<j> next = it.next();
            j jVar = next.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(next);
            } else {
                z11 |= jVar.d();
            }
        }
        ArrayList<h> arrayList = this.f2221i;
        ArrayList<h> arrayList2 = this.f2222j;
        if (z11) {
            arrayList.clear();
            arrayList2.clear();
            int size = l10.size();
            for (int i10 = 0; i10 < size; i10++) {
                h hVar = l10.get(i10);
                if ((hVar.f2260x & 32) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    arrayList.add(hVar);
                } else {
                    arrayList2.add(hVar);
                }
            }
        } else {
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(l());
        }
        this.f2223k = false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        if (g(i10, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    @NonNull
    public final ArrayList<h> l() {
        boolean z10 = this.h;
        ArrayList<h> arrayList = this.f2220g;
        if (!z10) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList<h> arrayList2 = this.f2219f;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVar = arrayList2.get(i10);
            if (hVar.isVisible()) {
                arrayList.add(hVar);
            }
        }
        this.h = false;
        this.f2223k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f2234w;
    }

    public boolean n() {
        return this.f2216c;
    }

    public boolean o() {
        return this.f2217d;
    }

    public final void p(boolean z10) {
        if (!this.f2228p) {
            if (z10) {
                this.h = true;
                this.f2223k = true;
            }
            CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.u;
            if (!copyOnWriteArrayList.isEmpty()) {
                w();
                Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference<j> next = it.next();
                    j jVar = next.get();
                    if (jVar == null) {
                        copyOnWriteArrayList.remove(next);
                    } else {
                        jVar.h();
                    }
                }
                v();
                return;
            }
            return;
        }
        this.f2229q = true;
        if (z10) {
            this.f2230r = true;
        }
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return q(findItem(i10), null, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        boolean z10;
        h g4 = g(i10, keyEvent);
        if (g4 != null) {
            z10 = q(g4, null, i11);
        } else {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            c(true);
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(MenuItem menuItem, j jVar, int i10) {
        boolean z10;
        v0.b bVar;
        boolean z11;
        h hVar = (h) menuItem;
        boolean z12 = false;
        if (hVar == null || !hVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = hVar.f2253p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(hVar)) {
            f fVar = hVar.f2251n;
            if (!fVar.e(fVar, hVar)) {
                Intent intent = hVar.f2245g;
                if (intent != null) {
                    try {
                        fVar.f2214a.startActivity(intent);
                    } catch (ActivityNotFoundException e10) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
                    }
                }
                v0.b bVar2 = hVar.A;
                if (bVar2 == null || !bVar2.e()) {
                    z10 = false;
                    bVar = hVar.A;
                    if (bVar == null && bVar.a()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!hVar.e()) {
                        z10 |= hVar.expandActionView();
                        if (z10) {
                            c(true);
                        }
                    } else if (!hVar.hasSubMenu() && !z11) {
                        if ((i10 & 1) == 0) {
                            c(true);
                        }
                    } else {
                        if ((i10 & 4) == 0) {
                            c(false);
                        }
                        if (!hVar.hasSubMenu()) {
                            m mVar = new m(this.f2214a, this, hVar);
                            hVar.f2252o = mVar;
                            mVar.setHeaderTitle(hVar.f2243e);
                        }
                        m mVar2 = hVar.f2252o;
                        if (z11) {
                            bVar.f(mVar2);
                        }
                        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (jVar != null) {
                                z12 = jVar.j(mVar2);
                            }
                            Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                WeakReference<j> next = it.next();
                                j jVar2 = next.get();
                                if (jVar2 == null) {
                                    copyOnWriteArrayList.remove(next);
                                } else if (!z12) {
                                    z12 = jVar2.j(mVar2);
                                }
                            }
                        }
                        z10 |= z12;
                        if (!z10) {
                            c(true);
                        }
                    }
                    return z10;
                }
            }
        }
        z10 = true;
        bVar = hVar.A;
        if (bVar == null) {
        }
        z11 = false;
        if (!hVar.e()) {
        }
        return z10;
    }

    public final void r(j jVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.u;
        Iterator<WeakReference<j>> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference<j> next = it.next();
            j jVar2 = next.get();
            if (jVar2 == null || jVar2 == jVar) {
                copyOnWriteArrayList.remove(next);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        ArrayList<h> arrayList;
        int size = size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            arrayList = this.f2219f;
            if (i12 < size) {
                if (arrayList.get(i12).f2240b == i10) {
                    break;
                } else {
                    i12++;
                }
            } else {
                i12 = -1;
                break;
            }
        }
        if (i12 >= 0) {
            int size2 = arrayList.size() - i12;
            while (true) {
                int i13 = i11 + 1;
                if (i11 >= size2 || arrayList.get(i12).f2240b != i10) {
                    break;
                }
                if (i12 >= 0 && i12 < arrayList.size()) {
                    arrayList.remove(i12);
                }
                i11 = i13;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        ArrayList<h> arrayList;
        int size = size();
        int i11 = 0;
        while (true) {
            arrayList = this.f2219f;
            if (i11 < size) {
                if (arrayList.get(i11).f2239a == i10) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 >= 0 && i11 < arrayList.size()) {
            arrayList.remove(i11);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).s(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 > 0 && (findItem = findItem(i11)) != null) {
            findItem.expandActionView();
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int i11;
        ArrayList<h> arrayList = this.f2219f;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            h hVar = arrayList.get(i12);
            if (hVar.f2240b == i10) {
                int i13 = hVar.f2260x & (-5);
                if (z11) {
                    i11 = 4;
                } else {
                    i11 = 0;
                }
                hVar.f2260x = i13 | i11;
                hVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f2234w = z10;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z10) {
        ArrayList<h> arrayList = this.f2219f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            h hVar = arrayList.get(i11);
            if (hVar.f2240b == i10) {
                hVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z10) {
        int i11;
        boolean z11;
        ArrayList<h> arrayList = this.f2219f;
        int size = arrayList.size();
        boolean z12 = false;
        for (int i12 = 0; i12 < size; i12++) {
            h hVar = arrayList.get(i12);
            if (hVar.f2240b == i10) {
                int i13 = hVar.f2260x;
                int i14 = i13 & (-9);
                if (z10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                int i15 = i14 | i11;
                hVar.f2260x = i15;
                if (i13 != i15) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    z12 = true;
                }
            }
        }
        if (z12) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f2216c = z10;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f2219f.size();
    }

    public final void t(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        if (view != null) {
            this.f2227o = view;
            this.f2225m = null;
            this.f2226n = null;
        } else {
            if (i10 > 0) {
                this.f2225m = this.f2215b.getText(i10);
            } else if (charSequence != null) {
                this.f2225m = charSequence;
            }
            if (i11 > 0) {
                this.f2226n = j0.a.getDrawable(this.f2214a, i11);
            } else if (drawable != null) {
                this.f2226n = drawable;
            }
            this.f2227o = null;
        }
        p(false);
    }

    public final void v() {
        this.f2228p = false;
        if (this.f2229q) {
            this.f2229q = false;
            p(this.f2230r);
        }
    }

    public final void w() {
        if (!this.f2228p) {
            this.f2228p = true;
            this.f2229q = false;
            this.f2230r = false;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return a(0, 0, 0, this.f2215b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f2215b.getString(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        h a10 = a(i10, i11, i12, charSequence);
        m mVar = new m(this.f2214a, this, a10);
        a10.f2252o = mVar;
        mVar.setHeaderTitle(a10.f2243e);
        return mVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f2215b.getString(i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f2215b.getString(i13));
    }

    public f k() {
        return this;
    }
}
