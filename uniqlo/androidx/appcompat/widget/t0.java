package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: SuggestionsAdapter.java */
/* loaded from: classes.dex */
public final class t0 extends e1.c implements View.OnClickListener {
    public static final /* synthetic */ int F = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;

    /* renamed from: s, reason: collision with root package name */
    public final SearchView f2686s;

    /* renamed from: t, reason: collision with root package name */
    public final SearchableInfo f2687t;
    public final Context u;

    /* renamed from: v, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f2688v;

    /* renamed from: w, reason: collision with root package name */
    public final int f2689w;

    /* renamed from: x, reason: collision with root package name */
    public int f2690x;

    /* renamed from: y, reason: collision with root package name */
    public ColorStateList f2691y;

    /* renamed from: z, reason: collision with root package name */
    public int f2692z;

    /* compiled from: SuggestionsAdapter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final TextView f2693a;

        /* renamed from: b, reason: collision with root package name */
        public final TextView f2694b;

        /* renamed from: c, reason: collision with root package name */
        public final ImageView f2695c;

        /* renamed from: d, reason: collision with root package name */
        public final ImageView f2696d;

        /* renamed from: e, reason: collision with root package name */
        public final ImageView f2697e;

        public a(View view) {
            this.f2693a = (TextView) view.findViewById(R.id.text1);
            this.f2694b = (TextView) view.findViewById(R.id.text2);
            this.f2695c = (ImageView) view.findViewById(R.id.icon1);
            this.f2696d = (ImageView) view.findViewById(R.id.icon2);
            this.f2697e = (ImageView) view.findViewById(com.uniqlo.sg.catalogue.R.id.edit_query);
        }
    }

    public t0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout());
        this.f2690x = 1;
        this.f2692z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
        this.E = -1;
        this.f2686s = searchView;
        this.f2687t = searchableInfo;
        this.f2689w = searchView.getSuggestionCommitIconResId();
        this.u = context;
        this.f2688v = weakHashMap;
    }

    public static String i(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013a  */
    @Override // e1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, Cursor cursor) {
        int i10;
        int i11;
        int i12;
        ImageView imageView;
        Drawable g4;
        Drawable g10;
        Drawable drawable;
        Drawable.ConstantState constantState;
        ActivityInfo activityInfo;
        int iconResource;
        String str;
        a aVar = (a) view.getTag();
        int i13 = this.E;
        if (i13 != -1) {
            i10 = cursor.getInt(i13);
        } else {
            i10 = 0;
        }
        TextView textView = aVar.f2693a;
        if (textView != null) {
            String i14 = i(cursor, this.f2692z);
            textView.setText(i14);
            if (TextUtils.isEmpty(i14)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.u;
        TextView textView2 = aVar.f2694b;
        if (textView2 != null) {
            String i15 = i(cursor, this.B);
            if (i15 != null) {
                if (this.f2691y == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(com.uniqlo.sg.catalogue.R.attr.textColorSearchUrl, typedValue, true);
                    this.f2691y = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(i15);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f2691y, null), 0, i15.length(), 33);
                str = spannableString;
            } else {
                str = i(cursor, this.A);
            }
            if (TextUtils.isEmpty(str)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(str);
            if (TextUtils.isEmpty(str)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView2 = aVar.f2695c;
        if (imageView2 != null) {
            int i16 = this.C;
            if (i16 == -1) {
                g10 = null;
            } else {
                g10 = g(cursor.getString(i16));
                if (g10 == null) {
                    ComponentName searchActivity = this.f2687t.getSearchActivity();
                    String flattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f2688v;
                    if (weakHashMap.containsKey(flattenToShortString)) {
                        Drawable.ConstantState constantState2 = weakHashMap.get(flattenToShortString);
                        if (constantState2 == null) {
                            g10 = null;
                        } else {
                            g10 = constantState2.newDrawable(context.getResources());
                        }
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            iconResource = activityInfo.getIconResource();
                        } catch (PackageManager.NameNotFoundException e10) {
                            Log.w("SuggestionsAdapter", e10.toString());
                        }
                        if (iconResource != 0) {
                            drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                            if (drawable == null) {
                                StringBuilder l10 = a2.p.l("Invalid icon resource ", iconResource, " for ");
                                l10.append(searchActivity.flattenToShortString());
                                Log.w("SuggestionsAdapter", l10.toString());
                            }
                            if (drawable != null) {
                                constantState = null;
                            } else {
                                constantState = drawable.getConstantState();
                            }
                            weakHashMap.put(flattenToShortString, constantState);
                            g10 = drawable;
                        }
                        drawable = null;
                        if (drawable != null) {
                        }
                        weakHashMap.put(flattenToShortString, constantState);
                        g10 = drawable;
                    }
                    if (g10 == null) {
                        g10 = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView2.setImageDrawable(g10);
            if (g10 == null) {
                imageView2.setVisibility(4);
            } else {
                imageView2.setVisibility(0);
                g10.setVisible(false, false);
                g10.setVisible(true, false);
            }
        }
        ImageView imageView3 = aVar.f2696d;
        if (imageView3 != null) {
            int i17 = this.D;
            if (i17 == -1) {
                g4 = null;
            } else {
                g4 = g(cursor.getString(i17));
            }
            imageView3.setImageDrawable(g4);
            if (g4 == null) {
                imageView3.setVisibility(8);
            } else {
                imageView3.setVisibility(0);
                g4.setVisible(false, false);
                i11 = 1;
                g4.setVisible(true, false);
                i12 = this.f2690x;
                imageView = aVar.f2697e;
                if (i12 == 2 && (i12 != i11 || (i10 & 1) == 0)) {
                    imageView.setVisibility(8);
                    return;
                }
                imageView.setVisibility(0);
                imageView.setTag(textView.getText());
                imageView.setOnClickListener(this);
            }
        }
        i11 = 1;
        i12 = this.f2690x;
        imageView = aVar.f2697e;
        if (i12 == 2) {
        }
        imageView.setVisibility(0);
        imageView.setTag(textView.getText());
        imageView.setOnClickListener(this);
    }

    @Override // e1.a
    public final void c(Cursor cursor) {
        try {
            super.c(cursor);
            if (cursor != null) {
                this.f2692z = cursor.getColumnIndex("suggest_text_1");
                this.A = cursor.getColumnIndex("suggest_text_2");
                this.B = cursor.getColumnIndex("suggest_text_2_url");
                this.C = cursor.getColumnIndex("suggest_icon_1");
                this.D = cursor.getColumnIndex("suggest_icon_2");
                this.E = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    @Override // e1.a
    public final String d(Cursor cursor) {
        String i10;
        String i11;
        if (cursor == null) {
            return null;
        }
        String i12 = i(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (i12 != null) {
            return i12;
        }
        SearchableInfo searchableInfo = this.f2687t;
        if (searchableInfo.shouldRewriteQueryFromData() && (i11 = i(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return i11;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (i10 = i(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return i10;
    }

    @Override // e1.a
    public final View e(ViewGroup viewGroup) {
        View inflate = this.f12398r.inflate(this.f12396p, viewGroup, false);
        inflate.setTag(new a(inflate));
        ((ImageView) inflate.findViewById(com.uniqlo.sg.catalogue.R.id.edit_query)).setImageResource(this.f2689w);
        return inflate;
    }

    public final Drawable f(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.u.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException(androidx.activity.b.d("Single path segment is not a resource ID: ", uri));
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException(androidx.activity.b.d("More than two path segments: ", uri));
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException(androidx.activity.b.d("No resource found for: ", uri));
                }
                throw new FileNotFoundException(androidx.activity.b.d("No path: ", uri));
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException(androidx.activity.b.d("No package found for authority: ", uri));
            }
        }
        throw new FileNotFoundException(androidx.activity.b.d("No authority: ", uri));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable g(String str) {
        Drawable newDrawable;
        Drawable newDrawable2;
        WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f2688v;
        Context context = this.u;
        Drawable drawable = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int parseInt = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + parseInt;
                Drawable.ConstantState constantState = weakHashMap.get(str2);
                if (constantState == null) {
                    newDrawable2 = null;
                } else {
                    newDrawable2 = constantState.newDrawable();
                }
                if (newDrawable2 != null) {
                    return newDrawable2;
                }
                Drawable drawable2 = j0.a.getDrawable(context, parseInt);
                if (drawable2 != null) {
                    weakHashMap.put(str2, drawable2.getConstantState());
                }
                return drawable2;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = weakHashMap.get(str);
                if (constantState2 == null) {
                    newDrawable = null;
                } else {
                    newDrawable = constantState2.newDrawable();
                }
                if (newDrawable != null) {
                    return newDrawable;
                }
                Uri parse = Uri.parse(str);
                try {
                } catch (FileNotFoundException e10) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + parse + ", " + e10.getMessage());
                    if (drawable != null) {
                        weakHashMap.put(str, drawable.getConstantState());
                    }
                    return drawable;
                }
                if ("android.resource".equals(parse.getScheme())) {
                    try {
                        drawable = f(parse);
                        if (drawable != null) {
                        }
                    } catch (Resources.NotFoundException unused3) {
                        throw new FileNotFoundException("Resource does not exist: " + parse);
                    }
                } else {
                    InputStream openInputStream = context.getContentResolver().openInputStream(parse);
                    if (openInputStream != null) {
                        try {
                            Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                            try {
                                openInputStream.close();
                            } catch (IOException e11) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + parse, e11);
                            }
                            drawable = createFromStream;
                            if (drawable != null) {
                            }
                        } finally {
                        }
                    } else {
                        throw new FileNotFoundException("Failed to open " + parse);
                    }
                }
            }
        }
        return drawable;
    }

    @Override // e1.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View inflate = this.f12398r.inflate(this.f12397q, viewGroup, false);
            if (inflate != null) {
                ((a) inflate.getTag()).f2693a.setText(e10.toString());
            }
            return inflate;
        }
    }

    @Override // e1.a, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View e11 = e(viewGroup);
            ((a) e11.getTag()).f2693a.setText(e10.toString());
            return e11;
        }
    }

    public final Cursor h(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.u.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        Bundle bundle;
        super.notifyDataSetChanged();
        Cursor cursor = this.f12388c;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        Bundle bundle;
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f12388c;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f2686s.p((CharSequence) tag);
        }
    }
}
