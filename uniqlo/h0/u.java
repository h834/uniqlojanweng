package h0;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: Person.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f15041a;

    /* renamed from: b, reason: collision with root package name */
    public final IconCompat f15042b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15043c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15044d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15045e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15046f;

    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    public static class a {
        public static u a(Person person) {
            IconCompat iconCompat;
            b bVar = new b();
            bVar.f15047a = person.getName();
            IconCompat iconCompat2 = null;
            if (person.getIcon() != null) {
                Icon icon = person.getIcon();
                PorterDuff.Mode mode = IconCompat.f3030k;
                icon.getClass();
                int c10 = IconCompat.c.c(icon);
                if (c10 != 2) {
                    if (c10 != 4) {
                        if (c10 != 6) {
                            iconCompat2 = new IconCompat(-1);
                            iconCompat2.f3032b = icon;
                        } else {
                            Uri a10 = IconCompat.a.a(icon);
                            a10.getClass();
                            String uri = a10.toString();
                            uri.getClass();
                            iconCompat = new IconCompat(6);
                            iconCompat.f3032b = uri;
                        }
                    } else {
                        Uri a11 = IconCompat.a.a(icon);
                        a11.getClass();
                        String uri2 = a11.toString();
                        uri2.getClass();
                        iconCompat = new IconCompat(4);
                        iconCompat.f3032b = uri2;
                    }
                    iconCompat2 = iconCompat;
                } else {
                    iconCompat2 = IconCompat.a(null, IconCompat.c.b(icon), IconCompat.c.a(icon));
                }
            }
            bVar.f15048b = iconCompat2;
            bVar.f15049c = person.getUri();
            bVar.f15050d = person.getKey();
            bVar.f15051e = person.isBot();
            bVar.f15052f = person.isImportant();
            return new u(bVar);
        }

        public static Person b(u uVar) {
            Person.Builder name = new Person.Builder().setName(uVar.f15041a);
            Icon icon = null;
            IconCompat iconCompat = uVar.f15042b;
            if (iconCompat != null) {
                iconCompat.getClass();
                icon = IconCompat.a.c(iconCompat, null);
            }
            return name.setIcon(icon).setUri(uVar.f15043c).setKey(uVar.f15044d).setBot(uVar.f15045e).setImportant(uVar.f15046f).build();
        }
    }

    /* compiled from: Person.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public CharSequence f15047a;

        /* renamed from: b, reason: collision with root package name */
        public IconCompat f15048b;

        /* renamed from: c, reason: collision with root package name */
        public String f15049c;

        /* renamed from: d, reason: collision with root package name */
        public String f15050d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f15051e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f15052f;
    }

    public u(b bVar) {
        this.f15041a = bVar.f15047a;
        this.f15042b = bVar.f15048b;
        this.f15043c = bVar.f15049c;
        this.f15044d = bVar.f15050d;
        this.f15045e = bVar.f15051e;
        this.f15046f = bVar.f15052f;
    }
}
