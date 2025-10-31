package d0;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import mp.t;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ConstraintLayoutStates.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11282a;

    /* renamed from: b, reason: collision with root package name */
    public int f11283b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f11284c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray<C0155a> f11285d = new SparseArray<>();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray<androidx.constraintlayout.widget.c> f11286e = new SparseArray<>();

    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: d0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0155a {

        /* renamed from: a, reason: collision with root package name */
        public final int f11287a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<b> f11288b = new ArrayList<>();

        /* renamed from: c, reason: collision with root package name */
        public final int f11289c;

        /* renamed from: d, reason: collision with root package name */
        public final androidx.constraintlayout.widget.c f11290d;

        public C0155a(Context context, XmlResourceParser xmlResourceParser) {
            this.f11289c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), t.f23577s);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f11287a = obtainStyledAttributes.getResourceId(index, this.f11287a);
                } else if (index == 1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f11289c);
                    this.f11289c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        this.f11290d = cVar;
                        cVar.c((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintLayoutStates.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final float f11291a;

        /* renamed from: b, reason: collision with root package name */
        public final float f11292b;

        /* renamed from: c, reason: collision with root package name */
        public final float f11293c;

        /* renamed from: d, reason: collision with root package name */
        public final float f11294d;

        /* renamed from: e, reason: collision with root package name */
        public final int f11295e;

        /* renamed from: f, reason: collision with root package name */
        public final androidx.constraintlayout.widget.c f11296f;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f11291a = Float.NaN;
            this.f11292b = Float.NaN;
            this.f11293c = Float.NaN;
            this.f11294d = Float.NaN;
            this.f11295e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), t.u);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f11295e);
                    this.f11295e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if ("layout".equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        this.f11296f = cVar;
                        cVar.c((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f11294d = obtainStyledAttributes.getDimension(index, this.f11294d);
                } else if (index == 2) {
                    this.f11292b = obtainStyledAttributes.getDimension(index, this.f11292b);
                } else if (index == 3) {
                    this.f11293c = obtainStyledAttributes.getDimension(index, this.f11293c);
                } else if (index == 4) {
                    this.f11291a = obtainStyledAttributes.getDimension(index, this.f11291a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        public final boolean a(float f10, float f11) {
            float f12 = this.f11291a;
            if (!Float.isNaN(f12) && f10 < f12) {
                return false;
            }
            float f13 = this.f11292b;
            if (!Float.isNaN(f13) && f11 < f13) {
                return false;
            }
            float f14 = this.f11293c;
            if (!Float.isNaN(f14) && f10 > f14) {
                return false;
            }
            float f15 = this.f11294d;
            if (!Float.isNaN(f15) && f11 > f15) {
                return false;
            }
            return true;
        }
    }

    public a(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f11282a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            C0155a c0155a = null;
            while (true) {
                char c10 = 1;
                if (eventType != 1) {
                    if (eventType != 0) {
                        if (eventType == 2) {
                            String name = xml.getName();
                            switch (name.hashCode()) {
                                case -1349929691:
                                    if (name.equals("ConstraintSet")) {
                                        c10 = 4;
                                        break;
                                    }
                                    break;
                                case 80204913:
                                    if (name.equals("State")) {
                                        c10 = 2;
                                        break;
                                    }
                                    break;
                                case 1382829617:
                                    if (name.equals("StateSet")) {
                                        break;
                                    }
                                    break;
                                case 1657696882:
                                    if (name.equals("layoutDescription")) {
                                        c10 = 0;
                                        break;
                                    }
                                    break;
                                case 1901439077:
                                    if (name.equals("Variant")) {
                                        c10 = 3;
                                        break;
                                    }
                                    break;
                            }
                            c10 = 65535;
                            if (c10 != 2) {
                                if (c10 != 3) {
                                    if (c10 == 4) {
                                        a(context, xml);
                                    }
                                } else {
                                    b bVar = new b(context, xml);
                                    if (c0155a != null) {
                                        c0155a.f11288b.add(bVar);
                                    }
                                }
                            } else {
                                C0155a c0155a2 = new C0155a(context, xml);
                                this.f11285d.put(c0155a2.f11287a, c0155a2);
                                c0155a = c0155a2;
                            }
                        }
                    } else {
                        xml.getName();
                    }
                    eventType = xml.next();
                } else {
                    return;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0226, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x0139. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        int i10;
        int eventType;
        c.a aVar;
        c.a f10;
        char c10;
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            String attributeName = xmlResourceParser.getAttributeName(i11);
            String attributeValue = xmlResourceParser.getAttributeValue(i11);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                if (attributeValue.contains("/")) {
                    i10 = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                } else {
                    i10 = -1;
                }
                if (i10 == -1) {
                    if (attributeValue.length() > 1) {
                        i10 = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    eventType = xmlResourceParser.getEventType();
                    aVar = null;
                } catch (IOException e10) {
                    e10.printStackTrace();
                } catch (XmlPullParserException e11) {
                    e11.printStackTrace();
                }
                while (eventType != 1) {
                    if (eventType != 0) {
                        char c11 = 3;
                        if (eventType != 2) {
                            if (eventType == 3) {
                                String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                                switch (lowerCase.hashCode()) {
                                    case -2075718416:
                                        if (lowerCase.equals("guideline")) {
                                            c10 = 3;
                                            break;
                                        }
                                        break;
                                    case -190376483:
                                        if (lowerCase.equals("constraint")) {
                                            c10 = 1;
                                            break;
                                        }
                                        break;
                                    case 426575017:
                                        if (lowerCase.equals("constraintoverride")) {
                                            c10 = 2;
                                            break;
                                        }
                                        break;
                                    case 2146106725:
                                        if (lowerCase.equals("constraintset")) {
                                            c10 = 0;
                                            break;
                                        }
                                        break;
                                }
                                c10 = 65535;
                                if (c10 != 0) {
                                    if (c10 == 1 || c10 == 2 || c10 == 3) {
                                        cVar.f2876c.put(Integer.valueOf(aVar.f2877a), aVar);
                                        aVar = null;
                                    }
                                } else {
                                    this.f11286e.put(i10, cVar);
                                    return;
                                }
                            }
                        } else {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        c11 = 6;
                                        break;
                                    }
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        c11 = 7;
                                        break;
                                    }
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        c11 = 1;
                                        break;
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        c11 = 4;
                                        break;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        c11 = 5;
                                        break;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        c11 = 2;
                                        break;
                                    }
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        c11 = '\t';
                                        break;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        break;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        c11 = '\b';
                                        break;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        c11 = 0;
                                        break;
                                    }
                                    break;
                            }
                            c11 = 65535;
                            switch (c11) {
                                case 0:
                                    f10 = androidx.constraintlayout.widget.c.f(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    aVar = f10;
                                    break;
                                case 1:
                                    f10 = androidx.constraintlayout.widget.c.f(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    aVar = f10;
                                    break;
                                case 2:
                                    f10 = androidx.constraintlayout.widget.c.f(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    f10.f2880d.f2895a = true;
                                    aVar = f10;
                                    break;
                                case 3:
                                    f10 = androidx.constraintlayout.widget.c.f(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    f10.f2880d.f2907h0 = 1;
                                    aVar = f10;
                                    break;
                                case 4:
                                    if (aVar != null) {
                                        aVar.f2878b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case 5:
                                    if (aVar != null) {
                                        aVar.f2881e.a(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case 6:
                                    if (aVar != null) {
                                        aVar.f2880d.a(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case 7:
                                    if (aVar != null) {
                                        aVar.f2879c.a(context, Xml.asAttributeSet(xmlResourceParser));
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                                case '\b':
                                case '\t':
                                    if (aVar != null) {
                                        androidx.constraintlayout.widget.a.a(context, xmlResourceParser, aVar.f2882f);
                                        break;
                                    } else {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                    }
                            }
                        }
                    } else {
                        xmlResourceParser.getName();
                    }
                    eventType = xmlResourceParser.next();
                }
                this.f11286e.put(i10, cVar);
                return;
            }
        }
    }
}
