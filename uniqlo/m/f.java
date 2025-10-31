package m;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.z0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import mp.t;
import org.xmlpull.v1.XmlPullParserException;
import v0.l;

/* compiled from: SupportMenuInflater.java */
/* loaded from: classes.dex */
public final class f extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f22969e;

    /* renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f22970f;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f22971a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f22972b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f22973c;

    /* renamed from: d, reason: collision with root package name */
    public Object f22974d;

    /* compiled from: SupportMenuInflater.java */
    /* loaded from: classes.dex */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        public static final Class<?>[] f22975c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        public final Object f22976a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f22977b;

        public a(Object obj, String str) {
            this.f22976a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f22977b = cls.getMethod(str, f22975c);
            } catch (Exception e10) {
                StringBuilder o10 = a0.f.o("Couldn't resolve menu item onClick handler ", str, " in class ");
                o10.append(cls.getName());
                InflateException inflateException = new InflateException(o10.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f22977b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f22976a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* compiled from: SupportMenuInflater.java */
    /* loaded from: classes.dex */
    public class b {
        public CharSequence A;
        public CharSequence B;

        /* renamed from: a, reason: collision with root package name */
        public final Menu f22978a;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public int f22985i;

        /* renamed from: j, reason: collision with root package name */
        public int f22986j;

        /* renamed from: k, reason: collision with root package name */
        public CharSequence f22987k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f22988l;

        /* renamed from: m, reason: collision with root package name */
        public int f22989m;

        /* renamed from: n, reason: collision with root package name */
        public char f22990n;

        /* renamed from: o, reason: collision with root package name */
        public int f22991o;

        /* renamed from: p, reason: collision with root package name */
        public char f22992p;

        /* renamed from: q, reason: collision with root package name */
        public int f22993q;

        /* renamed from: r, reason: collision with root package name */
        public int f22994r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f22995s;

        /* renamed from: t, reason: collision with root package name */
        public boolean f22996t;
        public boolean u;

        /* renamed from: v, reason: collision with root package name */
        public int f22997v;

        /* renamed from: w, reason: collision with root package name */
        public int f22998w;

        /* renamed from: x, reason: collision with root package name */
        public String f22999x;

        /* renamed from: y, reason: collision with root package name */
        public String f23000y;

        /* renamed from: z, reason: collision with root package name */
        public v0.b f23001z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;

        /* renamed from: b, reason: collision with root package name */
        public int f22979b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f22980c = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f22981d = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f22982e = 0;

        /* renamed from: f, reason: collision with root package name */
        public boolean f22983f = true;

        /* renamed from: g, reason: collision with root package name */
        public boolean f22984g = true;

        public b(Menu menu) {
            this.f22978a = menu;
        }

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f22973c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        public final void b(MenuItem menuItem) {
            boolean z10;
            MenuItem enabled = menuItem.setChecked(this.f22995s).setVisible(this.f22996t).setEnabled(this.u);
            boolean z11 = false;
            if (this.f22994r >= 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            enabled.setCheckable(z10).setTitleCondensed(this.f22988l).setIcon(this.f22989m);
            int i10 = this.f22997v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            String str = this.f23000y;
            f fVar = f.this;
            if (str != null) {
                if (!fVar.f22973c.isRestricted()) {
                    if (fVar.f22974d == null) {
                        fVar.f22974d = f.a(fVar.f22973c);
                    }
                    menuItem.setOnMenuItemClickListener(new a(fVar.f22974d, this.f23000y));
                } else {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
            }
            if (this.f22994r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.h) {
                    androidx.appcompat.view.menu.h hVar = (androidx.appcompat.view.menu.h) menuItem;
                    hVar.f2260x = (hVar.f2260x & (-5)) | 4;
                } else if (menuItem instanceof n.c) {
                    n.c cVar = (n.c) menuItem;
                    try {
                        Method method = cVar.f23805e;
                        p0.b bVar = cVar.f23804d;
                        if (method == null) {
                            cVar.f23805e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f23805e.invoke(bVar, Boolean.TRUE);
                    } catch (Exception e10) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
                    }
                }
            }
            String str2 = this.f22999x;
            if (str2 != null) {
                menuItem.setActionView((View) a(str2, f.f22969e, fVar.f22971a));
                z11 = true;
            }
            int i11 = this.f22998w;
            if (i11 > 0) {
                if (!z11) {
                    menuItem.setActionView(i11);
                } else {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                }
            }
            v0.b bVar2 = this.f23001z;
            if (bVar2 != null) {
                if (menuItem instanceof p0.b) {
                    ((p0.b) menuItem).a(bVar2);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.A;
            boolean z12 = menuItem instanceof p0.b;
            if (z12) {
                ((p0.b) menuItem).setContentDescription(charSequence);
            } else {
                l.h(menuItem, charSequence);
            }
            CharSequence charSequence2 = this.B;
            if (z12) {
                ((p0.b) menuItem).setTooltipText(charSequence2);
            } else {
                l.m(menuItem, charSequence2);
            }
            char c10 = this.f22990n;
            int i12 = this.f22991o;
            if (z12) {
                ((p0.b) menuItem).setAlphabeticShortcut(c10, i12);
            } else {
                l.g(menuItem, c10, i12);
            }
            char c11 = this.f22992p;
            int i13 = this.f22993q;
            if (z12) {
                ((p0.b) menuItem).setNumericShortcut(c11, i13);
            } else {
                l.k(menuItem, c11, i13);
            }
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                if (z12) {
                    ((p0.b) menuItem).setIconTintMode(mode);
                } else {
                    l.j(menuItem, mode);
                }
            }
            ColorStateList colorStateList = this.C;
            if (colorStateList != null) {
                if (z12) {
                    ((p0.b) menuItem).setIconTintList(colorStateList);
                } else {
                    l.i(menuItem, colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f22969e = clsArr;
        f22970f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f22973c = context;
        Object[] objArr = {context};
        this.f22971a = objArr;
        this.f22972b = objArr;
    }

    public static Object a(Context context) {
        if (context instanceof Activity) {
            return context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return context;
    }

    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        int i10;
        char charAt;
        char charAt2;
        boolean z10;
        ColorStateList colorStateList;
        b bVar = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            i10 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlResourceParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z11 = false;
        boolean z12 = false;
        String str = null;
        while (!z11) {
            if (eventType != 1) {
                Menu menu2 = bVar.f22978a;
                z11 = z11;
                z11 = z11;
                if (eventType != i10) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z12 && name2.equals(str)) {
                            z12 = false;
                            str = null;
                        } else if (name2.equals("group")) {
                            bVar.f22979b = 0;
                            bVar.f22980c = 0;
                            bVar.f22981d = 0;
                            bVar.f22982e = 0;
                            bVar.f22983f = true;
                            bVar.f22984g = true;
                            z11 = z11;
                        } else if (name2.equals("item")) {
                            z11 = z11;
                            if (!bVar.h) {
                                v0.b bVar2 = bVar.f23001z;
                                if (bVar2 != null && bVar2.a()) {
                                    bVar.h = true;
                                    bVar.b(menu2.addSubMenu(bVar.f22979b, bVar.f22985i, bVar.f22986j, bVar.f22987k).getItem());
                                    z11 = z11;
                                } else {
                                    bVar.h = true;
                                    bVar.b(menu2.add(bVar.f22979b, bVar.f22985i, bVar.f22986j, bVar.f22987k));
                                    z11 = z11;
                                }
                            }
                        } else {
                            z11 = z11;
                            if (name2.equals("menu")) {
                                z11 = true;
                            }
                        }
                    }
                } else if (!z12) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    f fVar = f.this;
                    if (equals) {
                        TypedArray obtainStyledAttributes = fVar.f22973c.obtainStyledAttributes(attributeSet, t.P);
                        bVar.f22979b = obtainStyledAttributes.getResourceId(1, 0);
                        bVar.f22980c = obtainStyledAttributes.getInt(3, 0);
                        bVar.f22981d = obtainStyledAttributes.getInt(4, 0);
                        bVar.f22982e = obtainStyledAttributes.getInt(5, 0);
                        bVar.f22983f = obtainStyledAttributes.getBoolean(2, true);
                        bVar.f22984g = obtainStyledAttributes.getBoolean(0, true);
                        obtainStyledAttributes.recycle();
                        z11 = z11;
                    } else if (name3.equals("item")) {
                        Context context = fVar.f22973c;
                        z0 z0Var = new z0(context, context.obtainStyledAttributes(attributeSet, t.Q));
                        bVar.f22985i = z0Var.i(2, 0);
                        bVar.f22986j = (z0Var.h(5, bVar.f22980c) & (-65536)) | (z0Var.h(6, bVar.f22981d) & 65535);
                        bVar.f22987k = z0Var.k(7);
                        bVar.f22988l = z0Var.k(8);
                        bVar.f22989m = z0Var.i(0, 0);
                        String j10 = z0Var.j(9);
                        if (j10 == null) {
                            charAt = 0;
                        } else {
                            charAt = j10.charAt(0);
                        }
                        bVar.f22990n = charAt;
                        bVar.f22991o = z0Var.h(16, 4096);
                        String j11 = z0Var.j(10);
                        if (j11 == null) {
                            charAt2 = 0;
                        } else {
                            charAt2 = j11.charAt(0);
                        }
                        bVar.f22992p = charAt2;
                        bVar.f22993q = z0Var.h(20, 4096);
                        if (z0Var.l(11)) {
                            bVar.f22994r = z0Var.a(11, false) ? 1 : 0;
                        } else {
                            bVar.f22994r = bVar.f22982e;
                        }
                        bVar.f22995s = z0Var.a(3, false);
                        bVar.f22996t = z0Var.a(4, bVar.f22983f);
                        bVar.u = z0Var.a(1, bVar.f22984g);
                        bVar.f22997v = z0Var.h(21, -1);
                        bVar.f23000y = z0Var.j(12);
                        bVar.f22998w = z0Var.i(13, 0);
                        bVar.f22999x = z0Var.j(15);
                        String j12 = z0Var.j(14);
                        if (j12 != null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10 && bVar.f22998w == 0 && bVar.f22999x == null) {
                            bVar.f23001z = (v0.b) bVar.a(j12, f22970f, fVar.f22972b);
                        } else {
                            if (z10) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            bVar.f23001z = null;
                        }
                        bVar.A = z0Var.k(17);
                        bVar.B = z0Var.k(22);
                        if (z0Var.l(19)) {
                            bVar.D = g0.c(z0Var.h(19, -1), bVar.D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            bVar.D = null;
                        }
                        if (z0Var.l(18)) {
                            bVar.C = z0Var.b(18);
                        } else {
                            bVar.C = colorStateList;
                        }
                        z0Var.n();
                        bVar.h = false;
                    } else if (name3.equals("menu")) {
                        bVar.h = true;
                        SubMenu addSubMenu = menu2.addSubMenu(bVar.f22979b, bVar.f22985i, bVar.f22986j, bVar.f22987k);
                        bVar.b(addSubMenu.getItem());
                        b(xmlResourceParser, attributeSet, addSubMenu);
                    } else {
                        str = name3;
                        z12 = true;
                    }
                }
                eventType = xmlResourceParser.next();
                i10 = 2;
                z11 = z11;
                z12 = z12;
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i10, Menu menu) {
        if (!(menu instanceof p0.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.f22973c.getResources().getLayout(i10);
                    b(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                    xmlResourceParser.close();
                } catch (XmlPullParserException e10) {
                    throw new InflateException("Error inflating menu XML", e10);
                }
            } catch (IOException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th2;
        }
    }
}
