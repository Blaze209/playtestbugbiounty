package net.zetetic.database.sqlcipher;

import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class SQLiteQueryBuilder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f41266f = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f41267a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f41268b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f41269c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41270d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SQLiteDatabase.CursorFactory f41271e = null;
}
