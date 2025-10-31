package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.z0;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import mp.t;
import v0.e0;
import v0.p0;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a, reason: collision with root package name */
    public h f2149a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f2150b;

    /* renamed from: c, reason: collision with root package name */
    public RadioButton f2151c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f2152d;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f2153e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f2154f;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f2155i;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f2156p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f2157q;

    /* renamed from: r, reason: collision with root package name */
    public final Drawable f2158r;

    /* renamed from: s, reason: collision with root package name */
    public final int f2159s;

    /* renamed from: t, reason: collision with root package name */
    public final Context f2160t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final Drawable f2161v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f2162w;

    /* renamed from: x, reason: collision with root package name */
    public LayoutInflater f2163x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2164y;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        z0 m4 = z0.m(getContext(), attributeSet, t.R, R.attr.listMenuViewStyle);
        this.f2158r = m4.e(5);
        this.f2159s = m4.i(1, -1);
        this.u = m4.a(7, false);
        this.f2160t = context;
        this.f2161v = m4.e(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f2162w = obtainStyledAttributes.hasValue(0);
        m4.n();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f2163x == null) {
            this.f2163x = LayoutInflater.from(getContext());
        }
        return this.f2163x;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        int i10;
        ImageView imageView = this.f2155i;
        if (imageView != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2156p;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2156p.getLayoutParams();
            rect.top = this.f2156p.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011f  */
    @Override // androidx.appcompat.view.menu.k.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(h hVar) {
        int i10;
        boolean z10;
        char c10;
        int i11;
        String sb2;
        boolean z11;
        char c11;
        char c12;
        this.f2149a = hVar;
        int i12 = 0;
        if (hVar.isVisible()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        setVisibility(i10);
        setTitle(hVar.f2243e);
        setCheckable(hVar.isCheckable());
        f fVar = hVar.f2251n;
        if (fVar.o()) {
            if (fVar.n()) {
                c12 = hVar.f2247j;
            } else {
                c12 = hVar.h;
            }
            if (c12 != 0) {
                z10 = true;
                fVar.n();
                if (z10) {
                    h hVar2 = this.f2149a;
                    f fVar2 = hVar2.f2251n;
                    if (fVar2.o()) {
                        if (fVar2.n()) {
                            c11 = hVar2.f2247j;
                        } else {
                            c11 = hVar2.h;
                        }
                        if (c11 != 0) {
                            z11 = true;
                        }
                    }
                    z11 = false;
                }
                i12 = 8;
                if (i12 == 0) {
                    TextView textView = this.f2154f;
                    h hVar3 = this.f2149a;
                    if (hVar3.f2251n.n()) {
                        c10 = hVar3.f2247j;
                    } else {
                        c10 = hVar3.h;
                    }
                    if (c10 == 0) {
                        sb2 = "";
                    } else {
                        f fVar3 = hVar3.f2251n;
                        Resources resources = fVar3.f2214a.getResources();
                        StringBuilder sb3 = new StringBuilder();
                        if (ViewConfiguration.get(fVar3.f2214a).hasPermanentMenuKey()) {
                            sb3.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        if (fVar3.n()) {
                            i11 = hVar3.f2248k;
                        } else {
                            i11 = hVar3.f2246i;
                        }
                        h.c(i11, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb3);
                        h.c(i11, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb3);
                        h.c(i11, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb3);
                        h.c(i11, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb3);
                        h.c(i11, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb3);
                        h.c(i11, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb3);
                        if (c10 != '\b') {
                            if (c10 != '\n') {
                                if (c10 != ' ') {
                                    sb3.append(c10);
                                } else {
                                    sb3.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                                }
                            } else {
                                sb3.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                            }
                        } else {
                            sb3.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                        }
                        sb2 = sb3.toString();
                    }
                    textView.setText(sb2);
                }
                if (this.f2154f.getVisibility() != i12) {
                    this.f2154f.setVisibility(i12);
                }
                setIcon(hVar.getIcon());
                setEnabled(hVar.isEnabled());
                setSubMenuArrowVisible(hVar.hasSubMenu());
                setContentDescription(hVar.f2254q);
            }
        }
        z10 = false;
        fVar.n();
        if (z10) {
        }
        i12 = 8;
        if (i12 == 0) {
        }
        if (this.f2154f.getVisibility() != i12) {
        }
        setIcon(hVar.getIcon());
        setEnabled(hVar.isEnabled());
        setSubMenuArrowVisible(hVar.hasSubMenu());
        setContentDescription(hVar.f2254q);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f2149a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.q(this, this.f2158r);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f2152d = textView;
        int i10 = this.f2159s;
        if (i10 != -1) {
            textView.setTextAppearance(this.f2160t, i10);
        }
        this.f2154f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f2155i = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2161v);
        }
        this.f2156p = (ImageView) findViewById(R.id.group_divider);
        this.f2157q = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f2150b != null && this.u) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2150b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        boolean z11;
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f2151c == null && this.f2153e == null) {
            return;
        }
        if ((this.f2149a.f2260x & 4) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (this.f2151c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f2151c = radioButton;
                LinearLayout linearLayout = this.f2157q;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2151c;
            view = this.f2153e;
        } else {
            if (this.f2153e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f2153e = checkBox;
                LinearLayout linearLayout2 = this.f2157q;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2153e;
            view = this.f2151c;
        }
        if (z10) {
            compoundButton.setChecked(this.f2149a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view != null && view.getVisibility() != 8) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        CheckBox checkBox2 = this.f2153e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f2151c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        boolean z11;
        CompoundButton compoundButton;
        if ((this.f2149a.f2260x & 4) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (this.f2151c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f2151c = radioButton;
                LinearLayout linearLayout = this.f2157q;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f2151c;
        } else {
            if (this.f2153e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f2153e = checkBox;
                LinearLayout linearLayout2 = this.f2157q;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f2153e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f2164y = z10;
        this.u = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        int i10;
        ImageView imageView = this.f2156p;
        if (imageView != null) {
            if (!this.f2162w && z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2149a.f2251n.getClass();
        boolean z10 = this.f2164y;
        if (!z10 && !this.u) {
            return;
        }
        ImageView imageView = this.f2150b;
        if (imageView == null && drawable == null && !this.u) {
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
            this.f2150b = imageView2;
            LinearLayout linearLayout = this.f2157q;
            if (linearLayout != null) {
                linearLayout.addView(imageView2, 0);
            } else {
                addView(imageView2, 0);
            }
        }
        if (drawable == null && !this.u) {
            this.f2150b.setVisibility(8);
            return;
        }
        ImageView imageView3 = this.f2150b;
        if (!z10) {
            drawable = null;
        }
        imageView3.setImageDrawable(drawable);
        if (this.f2150b.getVisibility() != 0) {
            this.f2150b.setVisibility(0);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f2152d.setText(charSequence);
            if (this.f2152d.getVisibility() != 0) {
                this.f2152d.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f2152d.getVisibility() != 8) {
            this.f2152d.setVisibility(8);
        }
    }
}
