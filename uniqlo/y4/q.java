package y4;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: GhostViewPlatform.java */
/* loaded from: classes.dex */
public class q implements o {

    /* renamed from: b, reason: collision with root package name */
    public static Class f36609b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f36610c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f36611d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f36612e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f36613f;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f36614i;

    /* renamed from: p, reason: collision with root package name */
    public static Field f36615p;

    /* renamed from: q, reason: collision with root package name */
    public static boolean f36616q;

    /* renamed from: a, reason: collision with root package name */
    public Object f36617a;

    public /* synthetic */ q() {
    }

    public void b(@NonNull View view, int i10) {
        if (!f36616q) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f36615p = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f36616q = true;
        }
        Field field = f36615p;
        if (field != null) {
            try {
                f36615p.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    @Override // y4.o
    public final void setVisibility(int i10) {
        ((View) this.f36617a).setVisibility(i10);
    }

    @Override // y4.o
    public final void a(ViewGroup viewGroup, View view) {
    }
}
