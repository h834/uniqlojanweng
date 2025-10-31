package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import i.n;
import java.lang.ref.WeakReference;
import mp.t;

/* loaded from: classes.dex */
public final class AlertController {
    public TextView A;
    public TextView B;
    public View C;
    public ListAdapter D;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final boolean J;
    public final c K;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2083a;

    /* renamed from: b, reason: collision with root package name */
    public final n f2084b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f2085c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2086d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f2087e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f2088f;

    /* renamed from: g, reason: collision with root package name */
    public RecycleListView f2089g;
    public View h;

    /* renamed from: i, reason: collision with root package name */
    public int f2090i;

    /* renamed from: k, reason: collision with root package name */
    public Button f2092k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f2093l;

    /* renamed from: m, reason: collision with root package name */
    public Message f2094m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f2095n;

    /* renamed from: o, reason: collision with root package name */
    public Button f2096o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f2097p;

    /* renamed from: q, reason: collision with root package name */
    public Message f2098q;

    /* renamed from: r, reason: collision with root package name */
    public Drawable f2099r;

    /* renamed from: s, reason: collision with root package name */
    public Button f2100s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f2101t;
    public Message u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f2102v;

    /* renamed from: w, reason: collision with root package name */
    public NestedScrollView f2103w;

    /* renamed from: y, reason: collision with root package name */
    public Drawable f2105y;

    /* renamed from: z, reason: collision with root package name */
    public ImageView f2106z;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2091j = false;

    /* renamed from: x, reason: collision with root package name */
    public int f2104x = 0;
    public int E = -1;
    public final a L = new a();

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: a, reason: collision with root package name */
        public final int f2107a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2108b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.T);
            this.f2108b = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f2107a = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            Message message4;
            AlertController alertController = AlertController.this;
            if (view == alertController.f2092k && (message4 = alertController.f2094m) != null) {
                message = Message.obtain(message4);
            } else if (view == alertController.f2096o && (message3 = alertController.f2098q) != null) {
                message = Message.obtain(message3);
            } else if (view == alertController.f2100s && (message2 = alertController.u) != null) {
                message = Message.obtain(message2);
            } else {
                message = null;
            }
            if (message != null) {
                message.sendToTarget();
            }
            alertController.K.obtainMessage(1, alertController.f2084b).sendToTarget();
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final Context f2110a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f2111b;

        /* renamed from: c, reason: collision with root package name */
        public Drawable f2112c;

        /* renamed from: d, reason: collision with root package name */
        public CharSequence f2113d;

        /* renamed from: e, reason: collision with root package name */
        public View f2114e;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f2115f;

        /* renamed from: g, reason: collision with root package name */
        public CharSequence f2116g;
        public DialogInterface.OnClickListener h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f2117i;

        /* renamed from: j, reason: collision with root package name */
        public DialogInterface.OnClickListener f2118j;

        /* renamed from: k, reason: collision with root package name */
        public CharSequence f2119k;

        /* renamed from: l, reason: collision with root package name */
        public DialogInterface.OnClickListener f2120l;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnDismissListener f2122n;

        /* renamed from: o, reason: collision with root package name */
        public DialogInterface.OnKeyListener f2123o;

        /* renamed from: p, reason: collision with root package name */
        public ListAdapter f2124p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f2125q;

        /* renamed from: r, reason: collision with root package name */
        public View f2126r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f2127s;

        /* renamed from: t, reason: collision with root package name */
        public int f2128t = -1;

        /* renamed from: m, reason: collision with root package name */
        public boolean f2121m = true;

        public b(ContextThemeWrapper contextThemeWrapper) {
            this.f2110a = contextThemeWrapper;
            this.f2111b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends Handler {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<DialogInterface> f2129a;

        public c(DialogInterface dialogInterface) {
            this.f2129a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != -3 && i10 != -2 && i10 != -1) {
                if (i10 == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
                return;
            }
            ((DialogInterface.OnClickListener) message.obj).onClick(this.f2129a.get(), message.what);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i10) {
            super(context, i10, R.id.text1, (Object[]) null);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, n nVar, Window window) {
        this.f2083a = context;
        this.f2084b = nVar;
        this.f2085c = window;
        this.K = new c(nVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, t.E, com.uniqlo.sg.catalogue.R.attr.alertDialogStyle, 0);
        this.F = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.G = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.H = obtainStyledAttributes.getResourceId(7, 0);
        this.I = obtainStyledAttributes.getResourceId(3, 0);
        this.J = obtainStyledAttributes.getBoolean(6, true);
        this.f2086d = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        nVar.c().w(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public static ViewGroup c(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void d(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message message;
        if (onClickListener != null) {
            message = this.K.obtainMessage(i10, onClickListener);
        } else {
            message = null;
        }
        if (i10 != -3) {
            if (i10 != -2) {
                if (i10 == -1) {
                    this.f2093l = charSequence;
                    this.f2094m = message;
                    this.f2095n = null;
                    return;
                }
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f2097p = charSequence;
            this.f2098q = message;
            this.f2099r = null;
            return;
        }
        this.f2101t = charSequence;
        this.u = message;
        this.f2102v = null;
    }
}
