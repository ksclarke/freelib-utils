package info.freelibrary.util.warnings;

/**
 * Constants for PMD's Java rules, for use in {@code @SuppressWarnings} annotations, e.g.,
 * <code>@SuppressWarnings(PMD.GOD_CLASS)</code>. PMD reads these annotations, and reports one that isn't needed as a
 * violation of {@link #UNNECESSARY_WARNING_SUPPRESSION}.
 *
 * <p>
 * The constants cover the rules in PMD 7.30.0 that aren't deprecated, plus a few older ones that are kept so code that
 * uses them still compiles. They leave out {@code PackageCase}, which reports on the package declaration, where an
 * annotation can't go.
 * </p>
 */
@SuppressWarnings({PMD.LONG_VARIABLE})
public final class PMD {

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#abstractclasswithoutabstractmethod */
    public static final String ABSTRACT_CLASS_WITHOUT_ABSTRACT_METHOD = "PMD.AbstractClassWithoutAbstractMethod";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#abstractclasswithoutanymethod */
    public static final String ABSTRACT_CLASS_WITHOUT_ANY_METHOD = "PMD.AbstractClassWithoutAnyMethod";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#accessorclassgeneration */
    public static final String ACCESSOR_CLASS_GENERATION = "PMD.AccessorClassGeneration";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#accessormethodgeneration */
    public static final String ACCESSOR_METHOD_GENERATION = "PMD.AccessorMethodGeneration";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#appendcharacterwithchar */
    public static final String APPEND_CHARACTER_WITH_CHAR = "PMD.AppendCharacterWithChar";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#arrayisstoreddirectly */
    public static final String ARRAY_IS_STORED_DIRECTLY = "PMD.ArrayIsStoredDirectly";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#assertequalsargumentorder */
    public static final String ASSERT_EQUALS_ARGUMENT_ORDER = "PMD.AssertEqualsArgumentOrder";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#assertstatementintest */
    public static final String ASSERT_STATEMENT_IN_TEST = "PMD.AssertStatementInTest";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#assignmentinoperand */
    public static final String ASSIGNMENT_IN_OPERAND = "PMD.AssignmentInOperand";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#assignmenttononfinalstatic */
    public static final String ASSIGNMENT_TO_NON_FINAL_STATIC = "PMD.AssignmentToNonFinalStatic";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#atleastoneconstructor */
    public static final String AT_LEAST_ONE_CONSTRUCTOR = "PMD.AtLeastOneConstructor";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidaccessibilityalteration */
    public static final String AVOID_ACCESSIBILITY_ALTERATION = "PMD.AvoidAccessibilityAlteration";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#avoidarrayloops */
    public static final String AVOID_ARRAY_LOOPS = "PMD.AvoidArrayLoops";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidassertasidentifier */
    public static final String AVOID_ASSERT_AS_IDENTIFIER = "PMD.AvoidAssertAsIdentifier";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidbranchingstatementaslastinloop */
    public static final String AVOID_BRANCHING_STMT_AS_LAST_IN_LOOP = "PMD.AvoidBranchingStatementAsLastInLoop";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#avoidcalendardatecreation */
    public static final String AVOID_CALENDAR_DATE_CREATION = "PMD.AvoidCalendarDateCreation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidcallingfinalize */
    public static final String AVOID_CALLING_FINALIZE = "PMD.AvoidCallingFinalize";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidcatchinggenericexception */
    public static final String AVOID_CATCHING_GENERIC_EXCEPTION = "PMD.AvoidCatchingGenericException";

    /**
     * Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidcatchingnpe
     *
     * <p>
     * PMD deprecated this rule in 7.18.0 and will remove it in 8.0.0; use {@link #AVOID_CATCHING_GENERIC_EXCEPTION}
     * instead, which now covers it.
     * </p>
     */
    public static final String AVOID_CATCHING_NPE = "PMD.AvoidCatchingNPE";

    /**
     * Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoiddecimalliteralsinbigdecimalconstructor
     */
    public static final String AVOID_DECIMAL_LITERALS_IN_BIG_DECIMAL_CTOR =
      "PMD.AvoidDecimalLiteralsInBigDecimalConstructor";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#avoiddeeplynestedifstmts */
    public static final String AVOID_DEEPLY_NESTED_IF_STMTS = "PMD.AvoidDeeplyNestedIfStmts";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#avoiddollarsigns */
    public static final String AVOID_DOLLAR_SIGNS = "PMD.AvoidDollarSigns";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidduplicateliterals */
    public static final String AVOID_DUPLICATE_LITERALS = "PMD.AvoidDuplicateLiterals";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidenumasidentifier */
    public static final String AVOID_ENUM_AS_IDENTIFIER = "PMD.AvoidEnumAsIdentifier";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidfieldnamematchingmethodname */
    public static final String AVOID_FIELD_NAME_MATCHING_METHOD_NAME = "PMD.AvoidFieldNameMatchingMethodName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidfieldnamematchingtypename */
    public static final String AVOID_FIELD_NAME_MATCHING_TYPE_NAME = "PMD.AvoidFieldNameMatchingTypeName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#avoidfilestream */
    public static final String AVOID_FILE_STREAM = "PMD.AvoidFileStream";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidinstanceofchecksincatchclause */
    public static final String AVOID_INSTANCEOF_CHECKS_IN_CATCH_CLAUSE = "PMD.AvoidInstanceofChecksInCatchClause";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#avoidinstantiatingobjectsinloops */
    public static final String AVOID_INSTANTIATING_OBJECTS_IN_LOOPS = "PMD.AvoidInstantiatingObjectsInLoops";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidliteralsinifcondition */
    public static final String AVOID_LITERALS_IN_IF_CONDITION = "PMD.AvoidLiteralsInIfCondition";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#avoidmessagedigestfield */
    public static final String AVOID_MESSAGE_DIGEST_FIELD = "PMD.AvoidMessageDigestField";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidmultipleunaryoperators */
    public static final String AVOID_MULTIPLE_UNARY_OPERATORS = "PMD.AvoidMultipleUnaryOperators";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#avoidprintstacktrace */
    public static final String AVOID_PRINT_STACK_TRACE = "PMD.AvoidPrintStackTrace";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#avoidreassigningcatchvariables */
    public static final String AVOID_REASSIGNING_CATCH_VARS = "PMD.AvoidReassigningCatchVariables";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#avoidreassigningloopvariables */
    public static final String AVOID_REASSIGNING_LOOP_VARIABLES = "PMD.AvoidReassigningLoopVariables";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#avoidreassigningparameters */
    public static final String AVOID_REASSIGNING_PARAMETERS = "PMD.AvoidReassigningParameters";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#avoidrethrowingexception */
    public static final String AVOID_RETHROWING_EXCEPTION = "PMD.AvoidRethrowingException";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#avoidstringbufferfield */
    public static final String AVOID_STRING_BUFFER_FIELD = "PMD.AvoidStringBufferField";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#avoidsynchronizedstatement */
    public static final String AVOID_SYNCHRONIZED_STATEMENT = "PMD.AvoidSynchronizedStatement";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#avoidsynchronizedatmethodlevel */
    public static final String AVOID_SYNC_AT_METHOD_LEVEL = "PMD.AvoidSynchronizedAtMethodLevel";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#avoidthreadgroup */
    public static final String AVOID_THREAD_GROUP = "PMD.AvoidThreadGroup";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#avoidthrowingnewinstanceofsameexception */
    public static final String AVOID_THROWING_NEW_INSTANCE_OF_SAME_EXCEPTION =
      "PMD.AvoidThrowingNewInstanceOfSameException";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#avoidthrowingnullpointerexception */
    public static final String AVOID_THROWING_NULLPOINTEREXCEPTION = "PMD.AvoidThrowingNullPointerException";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#avoidthrowingrawexceptiontypes */
    public static final String AVOID_THROWING_RAW_EXCEPTION_TYPES = "PMD.AvoidThrowingRawExceptionTypes";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#avoiduncheckedexceptionsinsignatures */
    public static final String AVOID_UNCHECKED_EXCEPTIONS_IN_SIGNATURES = "PMD.AvoidUncheckedExceptionsInSignatures";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#avoidusinghardcodedip */
    public static final String AVOID_USING_HARD_CODED_IP = "PMD.AvoidUsingHardCodedIP";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#avoidusingnativecode */
    public static final String AVOID_USING_NATIVE_CODE = "PMD.AvoidUsingNativeCode";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#avoidusingoctalvalues */
    public static final String AVOID_USING_OCTAL_VALUES = "PMD.AvoidUsingOctalValues";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#avoidusingvolatile */
    public static final String AVOID_USING_VOLATILE = "PMD.AvoidUsingVolatile";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#bigintegerinstantiation */
    public static final String BIG_INTEGER_INSTANTIATION = "PMD.BigIntegerInstantiation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#booleangetmethodname */
    public static final String BOOLEAN_GET_METHOD_NAME = "PMD.BooleanGetMethodName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#brokennullcheck */
    public static final String BROKEN_NULL_CHECK = "PMD.BrokenNullCheck";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#callsuperfirst */
    public static final String CALL_SUPER_FIRST = "PMD.CallSuperFirst";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#callsuperinconstructor */
    public static final String CALL_SUPER_IN_CONSTRUCTOR = "PMD.CallSuperInConstructor";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#callsuperlast */
    public static final String CALL_SUPER_LAST = "PMD.CallSuperLast";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#checkresultset */
    public static final String CHECK_RESULT_SET = "PMD.CheckResultSet";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#classcastexceptionwithtoarray */
    public static final String CLASS_CAST_EXCEPTION_WITH_TO_ARRAY = "PMD.ClassCastExceptionWithToArray";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#classnamingconventions */
    public static final String CLASS_NAMING_CONVENTIONS = "PMD.ClassNamingConventions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#classwithonlyprivateconstructorsshouldbefinal */
    public static final String CLASS_WITH_ONLY_PRIVATE_CTORS_SHOULD_BE_FINAL =
      "PMD.ClassWithOnlyPrivateConstructorsShouldBeFinal";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#clonemethodmustbepublic */
    public static final String CLONE_METHOD_MUST_BE_PUBLIC = "PMD.CloneMethodMustBePublic";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#clonemethodmustimplementcloneable */
    public static final String CLONE_METHOD_MUST_IMPLEMENT_CLONEABLE = "PMD.CloneMethodMustImplementCloneable";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#clonemethodreturntypemustmatchclassname */
    public static final String CLONE_METHOD_RETURN_TYPE_MUST_MATCH_CLASS_NAME =
      "PMD.CloneMethodReturnTypeMustMatchClassName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#closeresource */
    public static final String CLOSE_RESOURCE = "PMD.CloseResource";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#cognitivecomplexity */
    public static final String COGNITIVE_COMPLEXITY = "PMD.CognitiveComplexity";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#collapsibleifstatements */
    public static final String COLLAPSIBLE_IF_STATEMENTS = "PMD.CollapsibleIfStatements";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#collectiontypemismatch */
    public static final String COLLECTION_TYPE_MISMATCH = "PMD.CollectionTypeMismatch";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_documentation.html#commentcontent */
    public static final String COMMENT_CONTENT = "PMD.CommentContent";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#commentdefaultaccessmodifier */
    public static final String COMMENT_DEFAULT_ACCESS_MODIFIER = "PMD.CommentDefaultAccessModifier";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_documentation.html#commentrequired */
    public static final String COMMENT_REQUIRED = "PMD.CommentRequired";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_documentation.html#commentsize */
    public static final String COMMENT_SIZE = "PMD.CommentSize";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#compareobjectswithequals */
    public static final String COMPARE_OBJECTS_WITH_EQUALS = "PMD.CompareObjectsWithEquals";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#comparisonwithnan */
    public static final String COMPARISON_WITH_NAN = "PMD.ComparisonWithNaN";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#confusingargumenttovarargsmethod */
    public static final String CONFUSING_ARG_TO_VARARGS_METHOD = "PMD.ConfusingArgumentToVarargsMethod";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#confusingternary */
    public static final String CONFUSING_TERNARY = "PMD.ConfusingTernary";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#consecutiveappendsshouldreuse */
    public static final String CONSECUTIVE_APPENDS_SHOULD_REUSE = "PMD.ConsecutiveAppendsShouldReuse";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#consecutiveliteralappends */
    public static final String CONSECUTIVE_LITERAL_APPENDS = "PMD.ConsecutiveLiteralAppends";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#constantsininterface */
    public static final String CONSTANTS_IN_INTERFACE = "PMD.ConstantsInInterface";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#constructorcallsoverridablemethod */
    public static final String CONSTRUCTOR_CALLS_OVERRIDABLE_METHOD = "PMD.ConstructorCallsOverridableMethod";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#controlflowintest */
    public static final String CONTROL_FLOW_IN_TEST = "PMD.ControlFlowInTest";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#controlstatementbraces */
    public static final String CONTROL_STATEMENT_BRACES = "PMD.ControlStatementBraces";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#couplingbetweenobjects */
    public static final String COUPLING_BETWEEN_OBJECTS = "PMD.CouplingBetweenObjects";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#cyclomaticcomplexity */
    public static final String CYCLOMATIC_COMPLEXITY = "PMD.CyclomaticComplexity";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#cstylearraydeclaration */
    public static final String C_STYLE_ARRAY_DECLARATION = "PMD.CStyleArrayDeclaration";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_documentation.html#danglingjavadoc */
    public static final String DANGLING_JAVADOC = "PMD.DanglingJavadoc";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#dataclass */
    public static final String DATA_CLASS = "PMD.DataClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#defaultlabelnotlastinswitch */
    public static final String DEFAULT_LABEL_NOT_LAST_IN_SWITCH = "PMD.DefaultLabelNotLastInSwitch";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#detachedtestcase */
    public static final String DETACHED_TEST_CASE = "PMD.DetachedTestCase";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#dontcallthreadrun */
    public static final String DONT_CALL_THREAD_RUN = "PMD.DontCallThreadRun";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#dontusefloattypeforloopindices */
    public static final String DONT_USE_FLOAT_TYPE_FOR_LOOP_INDICES = "PMD.DontUseFloatTypeForLoopIndices";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#doublebraceinitialization */
    public static final String DOUBLE_BRACE_INITIALIZATION = "PMD.DoubleBraceInitialization";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#doublecheckedlocking */
    public static final String DOUBLE_CHECKED_LOCKING = "PMD.DoubleCheckedLocking";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#donotcallgarbagecollectionexplicitly */
    public static final String DO_NOT_CALL_GARBAGE_COLLECTION_EXPLICITLY = "PMD.DoNotCallGarbageCollectionExplicitly";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#donotextendjavalangerror */
    public static final String DO_NOT_EXTEND_JAVA_LANG_ERROR = "PMD.DoNotExtendJavaLangError";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#donotextendjavalangthrowable */
    public static final String DO_NOT_EXTEND_JAVA_LANG_THROWABLE = "PMD.DoNotExtendJavaLangThrowable";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#donothardcodesdcard */
    public static final String DO_NOT_HARD_CODE_SD_CARD = "PMD.DoNotHardCodeSDCard";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#donotterminatevm */
    public static final String DO_NOT_TERMINATE_VM = "PMD.DoNotTerminateVM";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#donotthrowexceptioninfinally */
    public static final String DO_NOT_THROW_EXCEPTION_IN_FINALLY = "PMD.DoNotThrowExceptionInFinally";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#donotusethreads */
    public static final String DO_NOT_USE_THREADS = "PMD.DoNotUseThreads";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#emptycatchblock */
    public static final String EMPTY_CATCH_BLOCK = "PMD.EmptyCatchBlock";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#emptycontrolstatement */
    public static final String EMPTY_CONTROL_STATEMENT = "PMD.EmptyControlStatement";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#emptyfinalizer */
    public static final String EMPTY_FINALIZER = "PMD.EmptyFinalizer";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#emptymethodinabstractclassshouldbeabstract */
    public static final String EMPTY_METHOD_IN_ABSTRACT_CLASS_SHOULD_BE_ABSTRACT =
      "PMD.EmptyMethodInAbstractClassShouldBeAbstract";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#enumcomparison */
    public static final String ENUM_COMPARISON = "PMD.EnumComparison";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#equalsnull */
    public static final String EQUALS_NULL = "PMD.EqualsNull";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#exceptionasflowcontrol */
    public static final String EXCEPTION_AS_FLOW_CONTROL = "PMD.ExceptionAsFlowControl";

    /**
     * Cf. https://docs.pmd-code.org/pmd-doc-6.55.0/pmd_rules_java_design.html#excessiveclasslength
     *
     * <p>
     * PMD removed this rule in 7.0.0; use {@link #NCSS_COUNT} instead. It's kept so code that uses it still compiles.
     * </p>
     */
    public static final String EXCESSIVE_CLASS_LENGTH = "PMD.ExcessiveClassLength";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#excessiveimports */
    public static final String EXCESSIVE_IMPORTS = "PMD.ExcessiveImports";

    /**
     * Cf. https://docs.pmd-code.org/pmd-doc-6.55.0/pmd_rules_java_design.html#excessivemethodlength
     *
     * <p>
     * PMD removed this rule in 7.0.0; use {@link #NCSS_COUNT} instead. It's kept so code that uses it still compiles.
     * </p>
     */
    public static final String EXCESSIVE_METHOD_LENGTH = "PMD.ExcessiveMethodLength";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#excessiveparameterlist */
    public static final String EXCESSIVE_PARAMETER_LIST = "PMD.ExcessiveParameterList";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#excessivepubliccount */
    public static final String EXCESSIVE_PUBLIC_COUNT = "PMD.ExcessivePublicCount";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#exhaustiveswitchhasdefault */
    public static final String EXHAUSTIVE_SWITCH_HAS_DEFAULT = "PMD.ExhaustiveSwitchHasDefault";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#extendsobject */
    public static final String EXTENDS_OBJECT = "PMD.ExtendsObject";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#fielddeclarationsshouldbeatstartofclass */
    public static final String FIELD_DECLS_SHOULD_BE_AT_START_OF_CLASS = "PMD.FieldDeclarationsShouldBeAtStartOfClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#fieldnamingconventions */
    public static final String FIELD_NAMING_CONVENTIONS = "PMD.FieldNamingConventions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#finalizedoesnotcallsuperfinalize */
    public static final String FINALIZE_DOES_NOT_CALL_SUPER_FINALIZE = "PMD.FinalizeDoesNotCallSuperFinalize";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#finalizeonlycallssuperfinalize */
    public static final String FINALIZE_ONLY_CALLS_SUPER_FINALIZE = "PMD.FinalizeOnlyCallsSuperFinalize";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#finalizeoverloaded */
    public static final String FINALIZE_OVERLOADED = "PMD.FinalizeOverloaded";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#finalizeshouldbeprotected */
    public static final String FINALIZE_SHOULD_BE_PROTECTED = "PMD.FinalizeShouldBeProtected";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#finalfieldcouldbestatic */
    public static final String FINAL_FIELD_COULD_BE_STATIC = "PMD.FinalFieldCouldBeStatic";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#finalparameterinabstractmethod */
    public static final String FINAL_PARAM_IN_ABSTRACT_METHOD = "PMD.FinalParameterInAbstractMethod";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#formalparameternamingconventions */
    public static final String FORMAL_PARAM_NAMING_CONVENTIONS = "PMD.FormalParameterNamingConventions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#forloopcanbeforeach */
    public static final String FOR_LOOP_CAN_BE_FOR_EACH = "PMD.ForLoopCanBeForeach";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#forloopshouldbewhileloop */
    public static final String FOR_LOOP_SHOULD_BE_WHILE_LOOP = "PMD.ForLoopShouldBeWhileLoop";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#forloopvariablecount */
    public static final String FOR_LOOP_VARIABLE_COUNT = "PMD.ForLoopVariableCount";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#godclass */
    public static final String GOD_CLASS = "PMD.GodClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#guardlogstatement */
    public static final String GUARD_LOG_STATEMENT = "PMD.GuardLogStatement";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_security.html#hardcodedcryptokey */
    public static final String HARD_CODED_CRYPTO_KEY = "PMD.HardCodedCryptoKey";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#idempotentoperations */
    public static final String IDEMPOTENT_OPERATIONS = "PMD.IdempotentOperations";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#identicalcatchbranches */
    public static final String IDENTICAL_CATCH_BRANCHES = "PMD.IdenticalCatchBranches";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#identicalconditionalbranches */
    public static final String IDENTICAL_CONDITIONAL_BRANCHES = "PMD.IdenticalConditionalBranches";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#immutablefield */
    public static final String IMMUTABLE_FIELD = "PMD.ImmutableField";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#implicitfunctionalinterface */
    public static final String IMPLICIT_FUNCTIONAL_INTERFACE = "PMD.ImplicitFunctionalInterface";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#implicitswitchfallthrough */
    public static final String IMPLICIT_SWITCH_FALL_THROUGH = "PMD.ImplicitSwitchFallThrough";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#inefficientemptystringcheck */
    public static final String INEFFICIENT_EMPTY_STRING_CHECK = "PMD.InefficientEmptyStringCheck";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#inefficientstringbuffering */
    public static final String INEFFICIENT_STRING_BUFFERING = "PMD.InefficientStringBuffering";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_security.html#insecurecryptoiv */
    public static final String INSECURE_CRYPTO_IV = "PMD.InsecureCryptoIv";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#instantiableutilityclass */
    public static final String INSTANTIABLE_UTILITY_CLASS = "PMD.InstantiableUtilityClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#instantiationtogetclass */
    public static final String INSTANTIATION_TO_GET_CLASS = "PMD.InstantiationToGetClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#insufficientstringbufferdeclaration */
    public static final String INSUFFICIENT_STRING_BUFFER_DECL = "PMD.InsufficientStringBufferDeclaration";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#internalapiusage */
    public static final String INTERNAL_API_USAGE = "PMD.InternalApiUsage";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#invalidjavabean */
    public static final String INVALID_JAVA_BEAN = "PMD.InvalidJavaBean";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#invalidlogmessageformat */
    public static final String INVALID_LOG_MESSAGE_FORMAT = "PMD.InvalidLogMessageFormat";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#jumbledincrementer */
    public static final String JUMBLED_INCREMENTER = "PMD.JumbledIncrementer";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#junit4suitesshouldusesuiteannotation */
    public static final String JUNIT4_SUITES_SHOULD_USE_SUITE_ANNO = "PMD.JUnit4SuitesShouldUseSuiteAnnotation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#junitjupitertestnoprivatemodifier */
    public static final String JUNIT_JUPITER_TEST_NO_PRIVATE_MODIFIER = "PMD.JUnitJupiterTestNoPrivateModifier";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#junitjupitertestshouldbepackageprivate */
    public static final String JUNIT_JUPITER_TEST_SHOULD_BE_PKG_PRIVATE = "PMD.JUnitJupiterTestShouldBePackagePrivate";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#junitspelling */
    public static final String JUNIT_SPELLING = "PMD.JUnitSpelling";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#junitstaticsuite */
    public static final String JUNIT_STATIC_SUITE = "PMD.JUnitStaticSuite";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#junituseexpected */
    public static final String JUNIT_USE_EXPECTED = "PMD.JUnitUseExpected";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#labeledstatement */
    public static final String LABELED_STATEMENT = "PMD.LabeledStatement";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#lambdacanbemethodreference */
    public static final String LAMBDA_CAN_BE_METHOD_REFERENCE = "PMD.LambdaCanBeMethodReference";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#lawofdemeter */
    public static final String LAW_OF_DEMETER = "PMD.LawOfDemeter";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#linguisticnaming */
    public static final String LINGUISTIC_NAMING = "PMD.LinguisticNaming";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#literalsfirstincomparisons */
    public static final String LITERALS_FIRST_IN_COMPARISONS = "PMD.LiteralsFirstInComparisons";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#localhomenamingconvention */
    public static final String LOCAL_HOME_NAMING_CONVENTION = "PMD.LocalHomeNamingConvention";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#localinterfacesessionnamingconvention */
    public static final String LOCAL_INTERFACE_SESSION_NAMING_CONVENTION = "PMD.LocalInterfaceSessionNamingConvention";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#localvariablecouldbefinal */
    public static final String LOCAL_VARIABLE_COULD_BE_FINAL = "PMD.LocalVariableCouldBeFinal";

    /**
     * Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#localvariabledeclarationshouldbeatstartofblock
     */
    public static final String LOCAL_VAR_DECL_SHOULD_BE_AT_START_OF_BLOCK =
      "PMD.LocalVariableDeclarationShouldBeAtStartOfBlock";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#localvariablenamingconventions */
    public static final String LOCAL_VAR_NAMING_CONVENTIONS = "PMD.LocalVariableNamingConventions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#logicinversion */
    public static final String LOGIC_INVERSION = "PMD.LogicInversion";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#longliteralendingwithlowercasel */
    public static final String LONG_LITERAL_ENDING_WITH_LOWERCASE_L = "PMD.LongLiteralEndingWithLowercaseL";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#longvariable */
    public static final String LONG_VARIABLE = "PMD.LongVariable";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#loosecoupling */
    public static final String LOOSE_COUPLING = "PMD.LooseCoupling";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#loosepackagecoupling */
    public static final String LOOSE_PACKAGE_COUPLING = "PMD.LoosePackageCoupling";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#mdbandsessionbeannamingconvention */
    public static final String MDB_AND_SESSION_BEAN_NAMING_CONVENTION = "PMD.MDBAndSessionBeanNamingConvention";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#methodargumentcouldbefinal */
    public static final String METHOD_ARGUMENT_COULD_BE_FINAL = "PMD.MethodArgumentCouldBeFinal";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#methodnamingconventions */
    public static final String METHOD_NAMING_CONVENTIONS = "PMD.MethodNamingConventions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#methodreturnsinternalarray */
    public static final String METHOD_RETURNS_INTERNAL_ARRAY = "PMD.MethodReturnsInternalArray";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#methodwithsamenameasenclosingclass */
    public static final String METHOD_WITH_SAME_NAME_AS_ENCLOSING_CLASS = "PMD.MethodWithSameNameAsEnclosingClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#misplacednullcheck */
    public static final String MISPLACED_NULL_CHECK = "PMD.MisplacedNullCheck";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#missingoverride */
    public static final String MISSING_OVERRIDE = "PMD.MissingOverride";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#missingserialversionuid */
    public static final String MISSING_SERIAL_VERSION_UID = "PMD.MissingSerialVersionUID";

    /**
     * Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#missingstaticmethodinnoninstantiatableclass
     */
    public static final String MISSING_STATIC_METHOD_IN_NON_INSTANTIATABLE_CLASS =
      "PMD.MissingStaticMethodInNonInstantiatableClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#modifierorder */
    public static final String MODIFIER_ORDER = "PMD.ModifierOrder";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#morethanonelogger */
    public static final String MORE_THAN_ONE_LOGGER = "PMD.MoreThanOneLogger";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#mutablestaticstate */
    public static final String MUTABLE_STATIC_STATE = "PMD.MutableStaticState";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#ncsscount */
    public static final String NCSS_COUNT = "PMD.NcssCount";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#noncaselabelinswitch */
    public static final String NON_CASE_LABEL_IN_SWITCH = "PMD.NonCaseLabelInSwitch";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#nonexhaustiveswitch */
    public static final String NON_EXHAUSTIVE_SWITCH = "PMD.NonExhaustiveSwitch";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#nonserializableclass */
    public static final String NON_SERIALIZABLE_CLASS = "PMD.NonSerializableClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#nonstaticinitializer */
    public static final String NON_STATIC_INITIALIZER = "PMD.NonStaticInitializer";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#nonthreadsafesingleton */
    public static final String NON_THREAD_SAFE_SINGLETON = "PMD.NonThreadSafeSingleton";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#nopackage */
    public static final String NO_PACKAGE = "PMD.NoPackage";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#nullassignment */
    public static final String NULL_ASSIGNMENT = "PMD.NullAssignment";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#npathcomplexity */
    public static final String N_PATH_COMPLEXITY = "PMD.NPathComplexity";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#onedeclarationperline */
    public static final String ONE_DECLARATION_PER_LINE = "PMD.OneDeclarationPerLine";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#onlyonereturn */
    public static final String ONLY_ONE_RETURN = "PMD.OnlyOneReturn";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#ondemandimport */
    public static final String ON_DEMAND_IMPORT = "PMD.OnDemandImport";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#optimizabletoarraycall */
    public static final String OPTIMIZABLE_TO_ARRAY_CALL = "PMD.OptimizableToArrayCall";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#overridebothequalsandhashcode */
    public static final String OVERRIDE_BOTH_EQUALS_AND_HASHCODE = "PMD.OverrideBothEqualsAndHashcode";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#overridebothequalsandhashcodeoncomparable */
    public static final String OVERRIDE_BOTH_EQUALS_AND_HASH_CODE_ON_COMPARABLE =
      "PMD.OverrideBothEqualsAndHashCodeOnComparable";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#overridingthreadrun */
    public static final String OVERRIDING_THREAD_RUN = "PMD.OverridingThreadRun";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#prematuredeclaration */
    public static final String PREMATURE_DECLARATION = "PMD.PrematureDeclaration";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#preservestacktrace */
    public static final String PRESERVE_STACK_TRACE = "PMD.PreserveStackTrace";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#primitivewrapperinstantiation */
    public static final String PRIMITIVE_WRAPPER_INSTANTIATION = "PMD.PrimitiveWrapperInstantiation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#propercloneimplementation */
    public static final String PROPER_CLONE_IMPLEMENTATION = "PMD.ProperCloneImplementation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#properlogger */
    public static final String PROPER_LOGGER = "PMD.ProperLogger";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#protectedmemberinfinalclass */
    public static final String PROTECTED_MEMBER_IN_FINAL_CLASS = "PMD.ProtectedMemberInFinalClass";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#publicmemberinnonpublictype */
    public static final String PUBLIC_MEMBER_IN_NON_PUBLIC_TYPE = "PMD.PublicMemberInNonPublicType";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#redundantfieldinitializer */
    public static final String REDUNDANT_FIELD_INITIALIZER = "PMD.RedundantFieldInitializer";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#relianceondefaultcharset */
    public static final String RELIANCE_ON_DEFAULT_CHARSET = "PMD.RelianceOnDefaultCharset";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#remoteinterfacenamingconvention */
    public static final String REMOTE_INTERFACE_NAMING_CONVENTION = "PMD.RemoteInterfaceNamingConvention";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#remotesessioninterfacenamingconvention */
    public static final String REMOTE_SESSION_INTERFACE_NAMING_CONVENTION =
      "PMD.RemoteSessionInterfaceNamingConvention";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#replaceenumerationwithiterator */
    public static final String REPLACE_ENUMERATION_WITH_ITERATOR = "PMD.ReplaceEnumerationWithIterator";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#replacehashtablewithmap */
    public static final String REPLACE_HASHTABLE_WITH_MAP = "PMD.ReplaceHashtableWithMap";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#replacejavautilcalendar */
    public static final String REPLACE_JAVA_UTIL_CALENDAR = "PMD.ReplaceJavaUtilCalendar";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#replacejavautildate */
    public static final String REPLACE_JAVA_UTIL_DATE = "PMD.ReplaceJavaUtilDate";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#replacejavautilvector */
    public static final String REPLACE_JAVA_UTIL_VECTOR = "PMD.ReplaceJavaUtilVector";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#returnemptycollectionratherthannull */
    public static final String RETURN_EMPTY_COLLECTION_RATHER_THAN_NULL = "PMD.ReturnEmptyCollectionRatherThanNull";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#returnfromfinallyblock */
    public static final String RETURN_FROM_FINALLY_BLOCK = "PMD.ReturnFromFinallyBlock";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#shortclassname */
    public static final String SHORT_CLASS_NAME = "PMD.ShortClassName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#shortmethodname */
    public static final String SHORT_METHOD_NAME = "PMD.ShortMethodName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#shortvariable */
    public static final String SHORT_VARIABLE = "PMD.ShortVariable";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#signaturedeclarethrowsexception */
    public static final String SIGNATURE_DECLARE_THROWS_EXCEPTION = "PMD.SignatureDeclareThrowsException";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#simpledateformatneedslocale */
    public static final String SIMPLE_DATE_FORMAT_NEEDS_LOCALE = "PMD.SimpleDateFormatNeedsLocale";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#simplifiabletestassertion */
    public static final String SIMPLIFIABLE_TEST_ASSERTION = "PMD.SimplifiableTestAssertion";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#simplifiedternary */
    public static final String SIMPLIFIED_TERNARY = "PMD.SimplifiedTernary";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#simplifybooleanexpressions */
    public static final String SIMPLIFY_BOOLEAN_EXPRESSIONS = "PMD.SimplifyBooleanExpressions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#simplifybooleanreturns */
    public static final String SIMPLIFY_BOOLEAN_RETURNS = "PMD.SimplifyBooleanReturns";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#simplifyconditional */
    public static final String SIMPLIFY_CONDITIONAL = "PMD.SimplifyConditional";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#singletonclassreturningnewinstance */
    public static final String SINGLETON_CLASS_RETURNING_NEW_INSTANCE = "PMD.SingletonClassReturningNewInstance";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#singlemethodsingleton */
    public static final String SINGLE_METHOD_SINGLETON = "PMD.SingleMethodSingleton";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#singularfield */
    public static final String SINGULAR_FIELD = "PMD.SingularField";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#staticejbfieldshouldbefinal */
    public static final String STATIC_EJB_FIELD_SHOULD_BE_FINAL = "PMD.StaticEJBFieldShouldBeFinal";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#stringbufferinstantiationwithchar */
    public static final String STRING_BUFFER_INSTANTIATION_WITH_CHAR = "PMD.StringBufferInstantiationWithChar";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#stringinstantiation */
    public static final String STRING_INSTANTIATION = "PMD.StringInstantiation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#stringtostring */
    public static final String STRING_TO_STRING = "PMD.StringToString";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#suspiciousequalsmethodname */
    public static final String SUSPICIOUS_EQUALS_METHOD_NAME = "PMD.SuspiciousEqualsMethodName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#suspicioushashcodemethodname */
    public static final String SUSPICIOUS_HASHCODE_METHOD_NAME = "PMD.SuspiciousHashcodeMethodName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#suspiciousoctalescape */
    public static final String SUSPICIOUS_OCTAL_ESCAPE = "PMD.SuspiciousOctalEscape";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#switchdensity */
    public static final String SWITCH_DENSITY = "PMD.SwitchDensity";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#systemprintln */
    public static final String SYSTEM_PRINTLN = "PMD.SystemPrintln";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#testclasswithouttestcases */
    public static final String TEST_CLASS_WITHOUT_TEST_CASES = "PMD.TestClassWithoutTestCases";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#toofewbranchesforswitch */
    public static final String TOO_FEW_BRANCHES_FOR_SWITCH = "PMD.TooFewBranchesForSwitch";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#toomanyfields */
    public static final String TOO_MANY_FIELDS = "PMD.TooManyFields";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#toomanymethods */
    public static final String TOO_MANY_METHODS = "PMD.TooManyMethods";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#toomanystaticimports */
    public static final String TOO_MANY_STATIC_IMPORTS = "PMD.TooManyStaticImports";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#typenamemismatch */
    public static final String TYPE_NAME_MISMATCH = "PMD.TypeNameMismatch";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#typeparameternamingconventions */
    public static final String TYPE_PARAM_NAMING_CONVENTIONS = "PMD.TypeParameterNamingConventions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_documentation.html#uncommentedemptyconstructor */
    public static final String UNCOMMENTED_EMPTY_CONSTRUCTOR = "PMD.UncommentedEmptyConstructor";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_documentation.html#uncommentedemptymethodbody */
    public static final String UNCOMMENTED_EMPTY_METHOD_BODY = "PMD.UncommentedEmptyMethodBody";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#unconditionalifstatement */
    public static final String UNCONDITIONAL_IF_STATEMENT = "PMD.UnconditionalIfStatement";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unittestassertionsshouldincludemessage */
    public static final String UNIT_TEST_ASSERTIONS_SHOULD_INCLUDE_MESSAGE =
      "PMD.UnitTestAssertionsShouldIncludeMessage";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unittestcontainstoomanyasserts */
    public static final String UNIT_TEST_CONTAINS_TOO_MANY_ASSERTS = "PMD.UnitTestContainsTooManyAsserts";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unittestshouldincludeassert */
    public static final String UNIT_TEST_SHOULD_INCLUDE_ASSERT = "PMD.UnitTestShouldIncludeAssert";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unittestshoulduseafterannotation */
    public static final String UNIT_TEST_SHOULD_USE_AFTER_ANNO = "PMD.UnitTestShouldUseAfterAnnotation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unittestshouldusebeforeannotation */
    public static final String UNIT_TEST_SHOULD_USE_BEFORE_ANNO = "PMD.UnitTestShouldUseBeforeAnnotation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unittestshouldusetestannotation */
    public static final String UNIT_TEST_SHOULD_USE_TEST_ANNO = "PMD.UnitTestShouldUseTestAnnotation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryannotationvalueelement */
    public static final String UNNECESSARY_ANNO_VALUE_ELEMENT = "PMD.UnnecessaryAnnotationValueElement";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryblock */
    public static final String UNNECESSARY_BLOCK = "PMD.UnnecessaryBlock";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#unnecessarybooleanassertion */
    public static final String UNNECESSARY_BOOLEAN_ASSERTION = "PMD.UnnecessaryBooleanAssertion";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryboxing */
    public static final String UNNECESSARY_BOXING = "PMD.UnnecessaryBoxing";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#unnecessarycasechange */
    public static final String UNNECESSARY_CASE_CHANGE = "PMD.UnnecessaryCaseChange";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessarycast */
    public static final String UNNECESSARY_CAST = "PMD.UnnecessaryCast";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryconstructor */
    public static final String UNNECESSARY_CONSTRUCTOR = "PMD.UnnecessaryConstructor";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#unnecessaryconversiontemporary */
    public static final String UNNECESSARY_CONVERSION_TEMPORARY = "PMD.UnnecessaryConversionTemporary";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryfullyqualifiedname */
    public static final String UNNECESSARY_FULLY_QUALIFIED_NAME = "PMD.UnnecessaryFullyQualifiedName";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryimport */
    public static final String UNNECESSARY_IMPORT = "PMD.UnnecessaryImport";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryinterfacedeclaration */
    public static final String UNNECESSARY_INTERFACE_DECL = "PMD.UnnecessaryInterfaceDeclaration";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessarymodifier */
    public static final String UNNECESSARY_MODIFIER = "PMD.UnnecessaryModifier";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessaryreturn */
    public static final String UNNECESSARY_RETURN = "PMD.UnnecessaryReturn";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#unnecessarysemicolon */
    public static final String UNNECESSARY_SEMICOLON = "PMD.UnnecessarySemicolon";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unnecessaryvarargsarraycreation */
    public static final String UNNECESSARY_VARARGS_ARRAY_CREATION = "PMD.UnnecessaryVarargsArrayCreation";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unnecessarywarningsuppression */
    public static final String UNNECESSARY_WARNING_SUPPRESSION = "PMD.UnnecessaryWarningSuppression";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#unsupportedjdkapiusage */
    public static final String UNSUPPORTED_JDK_API_USAGE = "PMD.UnsupportedJdkApiUsage";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#unsynchronizedstaticformatter */
    public static final String UNSYNCHRONIZED_STATIC_FORMATTER = "PMD.UnsynchronizedStaticFormatter";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unusedassignment */
    public static final String UNUSED_ASSIGNMENT = "PMD.UnusedAssignment";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unusedformalparameter */
    public static final String UNUSED_FORMAL_PARAMETER = "PMD.UnusedFormalParameter";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unusedlabel */
    public static final String UNUSED_LABEL = "PMD.UnusedLabel";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unusedlocalvariable */
    public static final String UNUSED_LOCAL_VARIABLE = "PMD.UnusedLocalVariable";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#unusednullcheckinequals */
    public static final String UNUSED_NULL_CHECK_IN_EQUALS = "PMD.UnusedNullCheckInEquals";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unusedprivatefield */
    public static final String UNUSED_PRIVATE_FIELD = "PMD.UnusedPrivateField";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#unusedprivatemethod */
    public static final String UNUSED_PRIVATE_METHOD = "PMD.UnusedPrivateMethod";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#unusedreturnvalue */
    public static final String UNUSED_RETURN_VALUE = "PMD.UnusedReturnValue";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_design.html#uselessoverridingmethod */
    public static final String USELESS_OVERRIDING_METHOD = "PMD.UselessOverridingMethod";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#uselessparentheses */
    public static final String USELESS_PARENTHESES = "PMD.UselessParentheses";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#uselessqualifiedthis */
    public static final String USELESS_QUALIFIED_THIS = "PMD.UselessQualifiedThis";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#uselessstringvalueof */
    public static final String USELESS_STRING_VALUE_OF = "PMD.UselessStringValueOf";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#usearraysaslist */
    public static final String USE_ARRAYS_AS_LIST = "PMD.UseArraysAsList";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#usecollectionisempty */
    public static final String USE_COLLECTION_IS_EMPTY = "PMD.UseCollectionIsEmpty";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#useconcurrenthashmap */
    public static final String USE_CONCURRENT_HASH_MAP = "PMD.UseConcurrentHashMap";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#usecorrectexceptionlogging */
    public static final String USE_CORRECT_EXCEPTION_LOGGING = "PMD.UseCorrectExceptionLogging";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#usediamondoperator */
    public static final String USE_DIAMOND_OPERATOR = "PMD.UseDiamondOperator";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#useenumcollections */
    public static final String USE_ENUM_COLLECTIONS = "PMD.UseEnumCollections";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#useequalstocomparestrings */
    public static final String USE_EQUALS_TO_COMPARE_STRINGS = "PMD.UseEqualsToCompareStrings";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#useexplicittypes */
    public static final String USE_EXPLICIT_TYPES = "PMD.UseExplicitTypes";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#useindexofchar */
    public static final String USE_INDEX_OF_CHAR = "PMD.UseIndexOfChar";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#useiostreamswithapachecommonsfileitem */
    public static final String USE_IO_STREAMS_WITH_APACHE_COMMONS_FILE_ITEM =
      "PMD.UseIOStreamsWithApacheCommonsFileItem";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#uselocalewithcaseconversions */
    public static final String USE_LOCALE_WITH_CASE_CONVERSIONS = "PMD.UseLocaleWithCaseConversions";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_multithreading.html#usenotifyallinsteadofnotify */
    public static final String USE_NOTIFY_ALL_INSTEAD_OF_NOTIFY = "PMD.UseNotifyAllInsteadOfNotify";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#useproperclassloader */
    public static final String USE_PROPER_CLASS_LOADER = "PMD.UseProperClassLoader";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#useshortarrayinitializer */
    public static final String USE_SHORT_ARRAY_INITIALIZER = "PMD.UseShortArrayInitializer";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#usestandardcharsets */
    public static final String USE_STANDARD_CHARSETS = "PMD.UseStandardCharsets";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#usestringbufferforstringappends */
    public static final String USE_STRING_BUFFER_FOR_STRING_APPENDS = "PMD.UseStringBufferForStringAppends";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_performance.html#usestringbufferlength */
    public static final String USE_STRING_BUFFER_LENGTH = "PMD.UseStringBufferLength";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#usetrywithresources */
    public static final String USE_TRY_WITH_RESOURCES = "PMD.UseTryWithResources";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#useunderscoresinnumericliterals */
    public static final String USE_UNDERSCORES_IN_NUMERIC_LITERALS = "PMD.UseUnderscoresInNumericLiterals";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#usevarargs */
    public static final String USE_VARARGS = "PMD.UseVarargs";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#variablecanbeinlined */
    public static final String VARIABLE_CAN_BE_INLINED = "PMD.VariableCanBeInlined";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_codestyle.html#variabledeclarationusagedistance */
    public static final String VAR_DECL_USAGE_DISTANCE = "PMD.VariableDeclarationUsageDistance";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_bestpractices.html#whileloopwithliteralboolean */
    public static final String WHILE_LOOP_WITH_LITERAL_BOOLEAN = "PMD.WhileLoopWithLiteralBoolean";

    /** Cf. https://docs.pmd-code.org/latest/pmd_rules_java_errorprone.html#wrongtestannotation */
    public static final String WRONG_TEST_ANNOTATION = "PMD.WrongTestAnnotation";

    /**
     * Constant classes have private constructors.
     */
    private PMD() {
        // This is intentionally left empty
    }

}
