package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import com.uniqlo.sg.catalogue.R;
import i.n;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: AlertDialog.java */
/* loaded from: classes.dex */
public final class b extends n implements DialogInterface {

    /* renamed from: f, reason: collision with root package name */
    public final AlertController f2133f;

    /* compiled from: AlertDialog.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final AlertController.b f2134a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2135b;

        public a(@NonNull Context context) {
            this(context, b.f(context, 0));
        }

        public final void a(int i10) {
            AlertController.b bVar = this.f2134a;
            bVar.f2115f = bVar.f2110a.getText(i10);
        }

        public final void b(int i10) {
            AlertController.b bVar = this.f2134a;
            bVar.f2113d = bVar.f2110a.getText(i10);
        }

        @NonNull
        public b create() {
            int i10;
            AlertController.b bVar = this.f2134a;
            b bVar2 = new b(bVar.f2110a, this.f2135b);
            View view = bVar.f2114e;
            AlertController alertController = bVar2.f2133f;
            if (view != null) {
                alertController.C = view;
            } else {
                CharSequence charSequence = bVar.f2113d;
                if (charSequence != null) {
                    alertController.f2087e = charSequence;
                    TextView textView = alertController.A;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f2112c;
                if (drawable != null) {
                    alertController.f2105y = drawable;
                    alertController.f2104x = 0;
                    ImageView imageView = alertController.f2106z;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f2106z.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar.f2115f;
            if (charSequence2 != null) {
                alertController.f2088f = charSequence2;
                TextView textView2 = alertController.B;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.f2116g;
            if (charSequence3 != null) {
                alertController.d(-1, charSequence3, bVar.h);
            }
            CharSequence charSequence4 = bVar.f2117i;
            if (charSequence4 != null) {
                alertController.d(-2, charSequence4, bVar.f2118j);
            }
            CharSequence charSequence5 = bVar.f2119k;
            if (charSequence5 != null) {
                alertController.d(-3, charSequence5, bVar.f2120l);
            }
            if (bVar.f2124p != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f2111b.inflate(alertController.G, (ViewGroup) null);
                if (bVar.f2127s) {
                    i10 = alertController.H;
                } else {
                    i10 = alertController.I;
                }
                ListAdapter listAdapter = bVar.f2124p;
                if (listAdapter == null) {
                    listAdapter = new AlertController.d(bVar.f2110a, i10);
                }
                alertController.D = listAdapter;
                alertController.E = bVar.f2128t;
                if (bVar.f2125q != null) {
                    recycleListView.setOnItemClickListener(new androidx.appcompat.app.a(bVar, alertController));
                }
                if (bVar.f2127s) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.f2089g = recycleListView;
            }
            View view2 = bVar.f2126r;
            if (view2 != null) {
                alertController.h = view2;
                alertController.f2090i = 0;
                alertController.f2091j = false;
            }
            bVar2.setCancelable(bVar.f2121m);
            if (bVar.f2121m) {
                bVar2.setCanceledOnTouchOutside(true);
            }
            bVar2.setOnCancelListener(null);
            bVar2.setOnDismissListener(bVar.f2122n);
            DialogInterface.OnKeyListener onKeyListener = bVar.f2123o;
            if (onKeyListener != null) {
                bVar2.setOnKeyListener(onKeyListener);
            }
            return bVar2;
        }

        @NonNull
        public Context getContext() {
            return this.f2134a.f2110a;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f2134a;
            bVar.f2117i = bVar.f2110a.getText(i10);
            bVar.f2118j = onClickListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f2134a;
            bVar.f2116g = bVar.f2110a.getText(i10);
            bVar.h = onClickListener;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f2134a.f2113d = charSequence;
            return this;
        }

        public a setView(View view) {
            this.f2134a.f2126r = view;
            return this;
        }

        public a(@NonNull Context context, int i10) {
            this.f2134a = new AlertController.b(new ContextThemeWrapper(context, b.f(context, i10)));
            this.f2135b = i10;
        }
    }

    public b(@NonNull Context context, int i10) {
        super(context, f(context, i10));
        this.f2133f = new AlertController(getContext(), this, getWindow());
    }

    public static int f(@NonNull Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final Button e(int i10) {
        AlertController alertController = this.f2133f;
        if (i10 != -3) {
            if (i10 != -2) {
                if (i10 != -1) {
                    alertController.getClass();
                    return null;
                }
                return alertController.f2092k;
            }
            return alertController.f2096o;
        }
        return alertController.f2100s;
    }

    @Override // i.n, androidx.activity.m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        boolean z10;
        int i10;
        View view;
        boolean z11;
        boolean z12;
        boolean z13;
        int i11;
        boolean z14;
        ListAdapter listAdapter;
        int i12;
        int i13;
        View findViewById;
        View findViewById2;
        super.onCreate(bundle);
        AlertController alertController = this.f2133f;
        alertController.f2084b.setContentView(alertController.F);
        Window window = alertController.f2085c;
        View findViewById3 = window.findViewById(R.id.parentPanel);
        View findViewById4 = findViewById3.findViewById(R.id.topPanel);
        View findViewById5 = findViewById3.findViewById(R.id.contentPanel);
        View findViewById6 = findViewById3.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(R.id.customPanel);
        View view2 = alertController.h;
        int i14 = 0;
        Context context = alertController.f2083a;
        if (view2 == null) {
            if (alertController.f2090i != 0) {
                view2 = LayoutInflater.from(context).inflate(alertController.f2090i, viewGroup, false);
            } else {
                view2 = null;
            }
        }
        if (view2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || !AlertController.a(view2)) {
            window.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view2, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f2091j) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (alertController.f2089g != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View findViewById7 = viewGroup.findViewById(R.id.topPanel);
        View findViewById8 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById9 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup c10 = AlertController.c(findViewById7, findViewById4);
        ViewGroup c11 = AlertController.c(findViewById8, findViewById5);
        ViewGroup c12 = AlertController.c(findViewById9, findViewById6);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        alertController.f2103w = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.f2103w.setNestedScrollingEnabled(false);
        TextView textView = (TextView) c11.findViewById(android.R.id.message);
        alertController.B = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f2088f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.f2103w.removeView(alertController.B);
                if (alertController.f2089g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.f2103w.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(alertController.f2103w);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(alertController.f2089g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    c11.setVisibility(8);
                }
            }
        }
        Button button = (Button) c12.findViewById(android.R.id.button1);
        alertController.f2092k = button;
        AlertController.a aVar = alertController.L;
        button.setOnClickListener(aVar);
        boolean isEmpty = TextUtils.isEmpty(alertController.f2093l);
        int i15 = alertController.f2086d;
        if (isEmpty && alertController.f2095n == null) {
            alertController.f2092k.setVisibility(8);
            i10 = 0;
        } else {
            alertController.f2092k.setText(alertController.f2093l);
            Drawable drawable = alertController.f2095n;
            if (drawable != null) {
                drawable.setBounds(0, 0, i15, i15);
                alertController.f2092k.setCompoundDrawables(alertController.f2095n, null, null, null);
            }
            alertController.f2092k.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) c12.findViewById(android.R.id.button2);
        alertController.f2096o = button2;
        button2.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f2097p) && alertController.f2099r == null) {
            alertController.f2096o.setVisibility(8);
        } else {
            alertController.f2096o.setText(alertController.f2097p);
            Drawable drawable2 = alertController.f2099r;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i15, i15);
                alertController.f2096o.setCompoundDrawables(alertController.f2099r, null, null, null);
            }
            alertController.f2096o.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) c12.findViewById(android.R.id.button3);
        alertController.f2100s = button3;
        button3.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f2101t) && alertController.f2102v == null) {
            alertController.f2100s.setVisibility(8);
            view = null;
        } else {
            alertController.f2100s.setText(alertController.f2101t);
            Drawable drawable3 = alertController.f2102v;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i15, i15);
                view = null;
                alertController.f2100s.setCompoundDrawables(alertController.f2102v, null, null, null);
            } else {
                view = null;
            }
            alertController.f2100s.setVisibility(0);
            i10 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (i10 == 1) {
                AlertController.b(alertController.f2092k);
            } else if (i10 == 2) {
                AlertController.b(alertController.f2096o);
            } else if (i10 == 4) {
                AlertController.b(alertController.f2100s);
            }
        }
        if (i10 != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12) {
            c12.setVisibility(8);
        }
        if (alertController.C != null) {
            c10.addView(alertController.C, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            alertController.f2106z = (ImageView) window.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(alertController.f2087e)) && alertController.J) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                alertController.A = textView2;
                textView2.setText(alertController.f2087e);
                int i16 = alertController.f2104x;
                if (i16 != 0) {
                    alertController.f2106z.setImageResource(i16);
                } else {
                    Drawable drawable4 = alertController.f2105y;
                    if (drawable4 != null) {
                        alertController.f2106z.setImageDrawable(drawable4);
                    } else {
                        alertController.A.setPadding(alertController.f2106z.getPaddingLeft(), alertController.f2106z.getPaddingTop(), alertController.f2106z.getPaddingRight(), alertController.f2106z.getPaddingBottom());
                        alertController.f2106z.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(R.id.title_template).setVisibility(8);
                alertController.f2106z.setVisibility(8);
                c10.setVisibility(8);
            }
        }
        if (viewGroup.getVisibility() != 8) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (c10 != null && c10.getVisibility() != 8) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (c12.getVisibility() != 8) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (!z14 && (findViewById2 = c11.findViewById(R.id.textSpacerNoButtons)) != null) {
            findViewById2.setVisibility(0);
        }
        if (i11 != 0) {
            NestedScrollView nestedScrollView2 = alertController.f2103w;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            if (alertController.f2088f == null && alertController.f2089g == null) {
                findViewById = view;
            } else {
                findViewById = c10.findViewById(R.id.titleDividerNoCustom);
            }
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
        } else {
            View findViewById10 = c11.findViewById(R.id.textSpacerNoTitle);
            if (findViewById10 != null) {
                findViewById10.setVisibility(0);
            }
        }
        AlertController.RecycleListView recycleListView = alertController.f2089g;
        if (recycleListView instanceof AlertController.RecycleListView) {
            recycleListView.getClass();
            if (!z14 || i11 == 0) {
                int paddingLeft = recycleListView.getPaddingLeft();
                if (i11 != 0) {
                    i12 = recycleListView.getPaddingTop();
                } else {
                    i12 = recycleListView.f2107a;
                }
                int paddingRight = recycleListView.getPaddingRight();
                if (z14) {
                    i13 = recycleListView.getPaddingBottom();
                } else {
                    i13 = recycleListView.f2108b;
                }
                recycleListView.setPadding(paddingLeft, i12, paddingRight, i13);
            }
        }
        if (!z13) {
            View view3 = alertController.f2089g;
            if (view3 == null) {
                view3 = alertController.f2103w;
            }
            if (view3 != null) {
                if (z14) {
                    i14 = 2;
                }
                View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.j.d(view3, i11 | i14, 3);
                if (findViewById11 != null) {
                    c11.removeView(findViewById11);
                }
                if (findViewById12 != null) {
                    c11.removeView(findViewById12);
                }
            }
        }
        AlertController.RecycleListView recycleListView2 = alertController.f2089g;
        if (recycleListView2 != null && (listAdapter = alertController.D) != null) {
            recycleListView2.setAdapter(listAdapter);
            int i17 = alertController.E;
            if (i17 > -1) {
                recycleListView2.setItemChecked(i17, true);
                recycleListView2.setSelection(i17);
            }
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        boolean z10;
        NestedScrollView nestedScrollView = this.f2133f.f2103w;
        if (nestedScrollView != null && nestedScrollView.e(keyEvent)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        boolean z10;
        NestedScrollView nestedScrollView = this.f2133f.f2103w;
        if (nestedScrollView != null && nestedScrollView.e(keyEvent)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // i.n, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f2133f;
        alertController.f2087e = charSequence;
        TextView textView = alertController.A;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
