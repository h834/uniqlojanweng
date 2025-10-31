package androidx.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.media3.common.u;
import androidx.media3.common.v;
import androidx.media3.common.x;
import f4.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public final int f5283a;

    /* renamed from: b, reason: collision with root package name */
    public final LayoutInflater f5284b;

    /* renamed from: c, reason: collision with root package name */
    public final CheckedTextView f5285c;

    /* renamed from: d, reason: collision with root package name */
    public final CheckedTextView f5286d;

    /* renamed from: e, reason: collision with root package name */
    public final a f5287e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f5288f;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f5289i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5290p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5291q;

    /* renamed from: r, reason: collision with root package name */
    public t f5292r;

    /* renamed from: s, reason: collision with root package name */
    public CheckedTextView[][] f5293s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5294t;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean z10;
            boolean z11;
            TrackSelectionView trackSelectionView = TrackSelectionView.this;
            CheckedTextView checkedTextView = trackSelectionView.f5285c;
            HashMap hashMap = trackSelectionView.f5289i;
            boolean z12 = true;
            if (view == checkedTextView) {
                trackSelectionView.f5294t = true;
                hashMap.clear();
            } else if (view == trackSelectionView.f5286d) {
                trackSelectionView.f5294t = false;
                hashMap.clear();
            } else {
                trackSelectionView.f5294t = false;
                Object tag = view.getTag();
                tag.getClass();
                b bVar = (b) tag;
                u uVar = bVar.f5296a.f4317b;
                v vVar = (v) hashMap.get(uVar);
                int i10 = bVar.f5297b;
                if (vVar == null) {
                    if (!trackSelectionView.f5291q && hashMap.size() > 0) {
                        hashMap.clear();
                    }
                    hashMap.put(uVar, new v(uVar, xd.t.w(Integer.valueOf(i10))));
                } else {
                    ArrayList arrayList = new ArrayList(vVar.f4261b);
                    boolean isChecked = ((CheckedTextView) view).isChecked();
                    if (trackSelectionView.f5290p && bVar.f5296a.f4318c) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        if (trackSelectionView.f5291q && trackSelectionView.f5288f.size() > 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            z12 = false;
                        }
                    }
                    if (isChecked && z12) {
                        arrayList.remove(Integer.valueOf(i10));
                        if (arrayList.isEmpty()) {
                            hashMap.remove(uVar);
                        } else {
                            hashMap.put(uVar, new v(uVar, arrayList));
                        }
                    } else if (!isChecked) {
                        if (z10) {
                            arrayList.add(Integer.valueOf(i10));
                            hashMap.put(uVar, new v(uVar, arrayList));
                        } else {
                            hashMap.put(uVar, new v(uVar, xd.t.w(Integer.valueOf(i10))));
                        }
                    }
                }
            }
            trackSelectionView.a();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final x.a f5296a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5297b;

        public b(x.a aVar, int i10) {
            this.f5296a = aVar;
            this.f5297b = i10;
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f5283a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f5284b = from;
        a aVar = new a();
        this.f5287e = aVar;
        this.f5292r = new f4.c(getResources());
        this.f5288f = new ArrayList();
        this.f5289i = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f5285c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(com.uniqlo.sg.catalogue.R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(aVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(com.uniqlo.sg.catalogue.R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f5286d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(com.uniqlo.sg.catalogue.R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(aVar);
        addView(checkedTextView2);
    }

    public final void a() {
        boolean z10;
        this.f5285c.setChecked(this.f5294t);
        boolean z11 = this.f5294t;
        HashMap hashMap = this.f5289i;
        if (!z11 && hashMap.size() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f5286d.setChecked(z10);
        for (int i10 = 0; i10 < this.f5293s.length; i10++) {
            v vVar = (v) hashMap.get(((x.a) this.f5288f.get(i10)).f4317b);
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f5293s[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (vVar != null) {
                        Object tag = checkedTextViewArr[i11].getTag();
                        tag.getClass();
                        this.f5293s[i10][i11].setChecked(vVar.f4261b.contains(Integer.valueOf(((b) tag).f5297b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    public final void b() {
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f5288f;
        boolean isEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.f5286d;
        CheckedTextView checkedTextView2 = this.f5285c;
        if (isEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.f5293s = new CheckedTextView[arrayList.size()];
        if (this.f5291q && arrayList.size() > 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            x.a aVar = (x.a) arrayList.get(i11);
            if (this.f5290p && aVar.f4318c) {
                z11 = true;
            } else {
                z11 = false;
            }
            CheckedTextView[][] checkedTextViewArr = this.f5293s;
            int i12 = aVar.f4316a;
            checkedTextViewArr[i11] = new CheckedTextView[i12];
            b[] bVarArr = new b[i12];
            for (int i13 = 0; i13 < aVar.f4316a; i13++) {
                bVarArr[i13] = new b(aVar, i13);
            }
            for (int i14 = 0; i14 < i12; i14++) {
                LayoutInflater layoutInflater = this.f5284b;
                if (i14 == 0) {
                    addView(layoutInflater.inflate(com.uniqlo.sg.catalogue.R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                if (!z11 && !z10) {
                    i10 = R.layout.simple_list_item_single_choice;
                } else {
                    i10 = R.layout.simple_list_item_multiple_choice;
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate(i10, (ViewGroup) this, false);
                checkedTextView3.setBackgroundResource(this.f5283a);
                t tVar = this.f5292r;
                b bVar = bVarArr[i14];
                checkedTextView3.setText(tVar.a(bVar.f5296a.f4317b.f4243d[bVar.f5297b]));
                checkedTextView3.setTag(bVarArr[i14]);
                if (aVar.f4319d[i14] != 4) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.f5287e);
                } else {
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                }
                this.f5293s[i11][i14] = checkedTextView3;
                addView(checkedTextView3);
            }
        }
        a();
    }

    public boolean getIsDisabled() {
        return this.f5294t;
    }

    public Map<u, v> getOverrides() {
        return this.f5289i;
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f5290p != z10) {
            this.f5290p = z10;
            b();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f5291q != z10) {
            this.f5291q = z10;
            if (!z10) {
                HashMap hashMap = this.f5289i;
                if (hashMap.size() > 1) {
                    ArrayList arrayList = this.f5288f;
                    HashMap hashMap2 = new HashMap();
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        v vVar = (v) hashMap.get(((x.a) arrayList.get(i10)).f4317b);
                        if (vVar != null && hashMap2.isEmpty()) {
                            hashMap2.put(vVar.f4260a, vVar);
                        }
                    }
                    hashMap.clear();
                    hashMap.putAll(hashMap2);
                }
            }
            b();
        }
    }

    public void setShowDisableOption(boolean z10) {
        int i10;
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        this.f5285c.setVisibility(i10);
    }

    public void setTrackNameProvider(t tVar) {
        tVar.getClass();
        this.f5292r = tVar;
        b();
    }
}
